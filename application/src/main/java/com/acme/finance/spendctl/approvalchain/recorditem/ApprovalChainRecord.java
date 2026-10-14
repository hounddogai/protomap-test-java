package com.acme.finance.spendctl.approvalchain.recorditem;

import com.acme.finance.kit.text.Text;

/** One approval chain record, with what the planners need to act on it. */
public final class ApprovalChainRecord {
    private String code;
    private final String name;
    private final String phone;
    private final double threshold;
    private int bookingDate;
    private int createdAt;
    private double approvalLimit;
    private final double margin;
    private String costCenter;
    private int revision;
    private final double score;
    private ApprovalChainRecordStatus status;

    public ApprovalChainRecord(
            String code,
            String name,
            String phone,
            double threshold,
            int bookingDate,
            int createdAt,
            double approvalLimit,
            double margin,
            String costCenter,
            int revision,
            double score,
            ApprovalChainRecordStatus status) {
        this.code = code;
        this.name = name;
        this.phone = phone;
        this.threshold = threshold;
        this.bookingDate = bookingDate;
        this.createdAt = createdAt;
        this.approvalLimit = approvalLimit;
        this.margin = margin;
        this.costCenter = costCenter;
        this.revision = revision;
        this.score = score;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public String getPhone() {
        return phone;
    }

    public double getThreshold() {
        return threshold;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public void setBookingDate(int bookingDate) {
        this.bookingDate = bookingDate;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public void setApprovalLimit(double approvalLimit) {
        this.approvalLimit = approvalLimit;
    }

    public double getMargin() {
        return margin;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public void setCostCenter(String costCenter) {
        this.costCenter = costCenter;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public double getScore() {
        return score;
    }

    public ApprovalChainRecordStatus getStatus() {
        return status;
    }

    public void setStatus(ApprovalChainRecordStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case FAILED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(ApprovalChainRecordStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case DONE, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                switch (next) {
                    case DONE, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                switch (next) {
                    case DONE, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case DONE -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(ApprovalChainRecordStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("approval chain record %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
        this.revision += 1;
    }

    public String label() {
        return String.format("%s %s", "approval chain record", code);
    }

    public double projectedValue() {
        return Math.round((threshold + margin) * 100.0) / 100.0;
    }

    public ApprovalChainRecord copy() {
        return new ApprovalChainRecord(
                code,
                name,
                phone,
                threshold,
                bookingDate,
                createdAt,
                approvalLimit,
                margin,
                costCenter,
                revision,
                score,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
