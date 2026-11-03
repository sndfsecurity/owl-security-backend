package com.owlsecurity.portal.entity;
import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "reports")
public class Report {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long clientId;
    private String shopName;

    private String reportDate;

    private String reportTime;

    private String status;

    private String priority;
   
    @ElementCollection(fetch = FetchType.LAZY)
    @org.hibernate.annotations.BatchSize(size = 20)
    @CollectionTable(
        name = "report_images",
        joinColumns = @JoinColumn(name = "report_id")
    )
    @Column(name = "image_url")
    private List<String> imageUrls;
    
    
    @ElementCollection(fetch = FetchType.LAZY)
    @org.hibernate.annotations.BatchSize(size = 20)
    @CollectionTable(
        name = "report_videos",
        joinColumns = @JoinColumn(name = "report_id")
    )
    @Column(name = "video_url")
    private List<String> videoUrls;
    
	private String videoUrl;
    
    private String videoPath; 
    
    private String pdfUrl;
    
    private String reportLifecycle = "SUBMITTED";   
    
    @Lob
    @Column(columnDefinition = "LONGTEXT")
    private String draftData;

    private LocalDateTime updatedAt =
            LocalDateTime.now(java.time.ZoneId.of("Asia/Kolkata"));
    

    @Lob
    @Column(columnDefinition = "LONGTEXT")
    private String notes;

//    private LocalDateTime createdAt;
    
    private LocalDateTime createdAt =
            LocalDateTime.now(
                    java.time.ZoneId.of("Asia/Kolkata"));
    
    

    public Report() {
    }

    public Long getId() {
        return id;
    }

    public Long getClientId() {
        return clientId;
    }

    public void setClientId(Long clientId) {
        this.clientId = clientId;
    }

    public String getReportDate() {
        return reportDate;
    }

    public void setReportDate(String reportDate) {
        this.reportDate = reportDate;
    }

    public String getReportTime() {
        return reportTime;
    }

    public void setReportTime(String reportTime) {
        this.reportTime = reportTime;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getPriority() {
        return priority;
    }

    public void setPriority(String priority) {
        this.priority = priority;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
    
    
    
    public String getVideoUrl() {
		return videoUrl;
	}

	public void setVideoUrl(String videoUrl) {
		this.videoUrl = videoUrl;
	}

	public String getVideoPath() {
		return videoPath;
	}

	public void setVideoPath(String videoPath) {
		this.videoPath = videoPath;
	}
	
	public List<String> getImageUrls() {
		return imageUrls;
	}

	public void setImageUrls(List<String> imageUrls) {
		this.imageUrls = imageUrls;
	}

	public void setId(Long id) {
		this.id = id;
	}
	
	public String getPdfUrl() {
	    return pdfUrl;
	}

	public void setPdfUrl(String pdfUrl) {
	    this.pdfUrl = pdfUrl;
	}
	
	public List<String> getVideoUrls() {
	    return videoUrls;
	}

	public void setVideoUrls(List<String> videoUrls) {
	    this.videoUrls = videoUrls;
	}
	
	public String getReportLifecycle() {
	    return reportLifecycle;
	}

	public void setReportLifecycle(String reportLifecycle) {
	    this.reportLifecycle = reportLifecycle;
	}

	public String getDraftData() {
	    return draftData;
	}

	public void setDraftData(String draftData) {
	    this.draftData = draftData;
	}

	public LocalDateTime getUpdatedAt() {
	    return updatedAt;
	}

	public void setUpdatedAt(LocalDateTime updatedAt) {
	    this.updatedAt = updatedAt;
	}
	public String getShopName() {
	    return shopName;
	}

	public void setShopName(String shopName) {
	    this.shopName = shopName;
	}
}