package com.acme.finance.regreport.template.templateaudit;

import com.acme.finance.kit.text.Text;

/** The record of a scheduled template audit and its current status. */
public final class ScheduledTemplateAudit {
    private final String code;
    private String label;
    private String name;
    private double approvalLimit;
    private final boolean approved;
    private double maximum;
    private final String reviewer;
    private final double floorValue;
    private ScheduledTemplateAuditStatus status;

    public ScheduledTemplateAudit(
            String code,
            String label,
            String name,
            double approvalLimit,
            boolean approved,
            double maximum,
            String reviewer,
            double floorValue,
            ScheduledTemplateAuditStatus status) {
        this.code = code;
        this.label = label;
        this.name = name;
        this.approvalLimit = approvalLimit;
        this.approved = approved;
        this.maximum = maximum;
        this.reviewer = reviewer;
        this.floorValue = floorValue;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public void setApprovalLimit(double approvalLimit) {
        this.approvalLimit = approvalLimit;
    }

    public boolean isApproved() {
        return approved;
    }

    public double getMaximum() {
        return maximum;
    }

    public void setMaximum(double maximum) {
        this.maximum = maximum;
    }

    public String getReviewer() {
        return reviewer;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public ScheduledTemplateAuditStatus getStatus() {
        return status;
    }

    public void setStatus(ScheduledTemplateAuditStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case ARCHIVED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(ScheduledTemplateAuditStatus next) {
        switch (status) {
            case OPEN -> {
                return next == ScheduledTemplateAuditStatus.ARCHIVED;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case REOPENED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                return next == ScheduledTemplateAuditStatus.REOPENED || next == ScheduledTemplateAuditStatus.ARCHIVED;
            }
            case REOPENED -> {
                return next == ScheduledTemplateAuditStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(ScheduledTemplateAuditStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("scheduled template audit %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "scheduled template audit", code);
    }

    public double adjustedLoad() {
        return Math.round((approvalLimit - maximum) * 100.0) / 100.0;
    }

    public ScheduledTemplateAudit copy() {
        return new ScheduledTemplateAudit(
                code,
                label,
                name,
                approvalLimit,
                approved,
                maximum,
                reviewer,
                floorValue,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
