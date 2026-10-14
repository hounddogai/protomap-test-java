package com.acme.finance.taxops.filing.audit;

import com.acme.finance.kit.text.Text;

/** A global filing audit. Its code is unique within a tenant. */
public final class GlobalFilingAudit {
    private String code;
    private String label;
    private String category;
    private final double weight;
    private int createdAt;
    private final String description;
    private final boolean approved;
    private final int graceDays;
    private final String ownerId;
    private final double ratio;
    private GlobalFilingAuditStatus status;

    public GlobalFilingAudit(
            String code,
            String label,
            String category,
            double weight,
            int createdAt,
            String description,
            boolean approved,
            int graceDays,
            String ownerId,
            double ratio,
            GlobalFilingAuditStatus status) {
        this.code = code;
        this.label = label;
        this.category = category;
        this.weight = weight;
        this.createdAt = createdAt;
        this.description = description;
        this.approved = approved;
        this.graceDays = graceDays;
        this.ownerId = ownerId;
        this.ratio = ratio;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public double getWeight() {
        return weight;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public String getDescription() {
        return description;
    }

    public boolean isApproved() {
        return approved;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public double getRatio() {
        return ratio;
    }

    public GlobalFilingAuditStatus getStatus() {
        return status;
    }

    public void setStatus(GlobalFilingAuditStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CANCELLED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(GlobalFilingAuditStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == GlobalFilingAuditStatus.CANCELLED;
            }
            case SCHEDULED -> {
                switch (next) {
                    case IN_PROGRESS -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case COMPLETED, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case COMPLETED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(GlobalFilingAuditStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("global filing audit %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s %s", "global filing audit", code);
    }

    public double projectedValue() {
        return Math.round((ratio - (double) graceDays) * 100.0) / 100.0;
    }

    public GlobalFilingAudit copy() {
        return new GlobalFilingAudit(
                code,
                label,
                category,
                weight,
                createdAt,
                description,
                approved,
                graceDays,
                ownerId,
                ratio,
                status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
