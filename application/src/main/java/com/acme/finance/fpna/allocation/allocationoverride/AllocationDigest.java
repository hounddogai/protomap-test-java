package com.acme.finance.fpna.allocation.allocationoverride;

import com.acme.finance.kit.text.Text;

/** The record of a allocation digest and its current status. */
public final class AllocationDigest {
    private final String code;
    private final String title;
    private int quantity;
    private final String contactEmail;
    private final boolean archived;
    private String entityCode;
    private int createdAt;
    private final double threshold;
    private final String glAccount;
    private final String timezone;
    private final String fiscalPeriod;
    private AllocationDigestStatus status;

    public AllocationDigest(
            String code,
            String title,
            int quantity,
            String contactEmail,
            boolean archived,
            String entityCode,
            int createdAt,
            double threshold,
            String glAccount,
            String timezone,
            String fiscalPeriod,
            AllocationDigestStatus status) {
        this.code = code;
        this.title = title;
        this.quantity = quantity;
        this.contactEmail = contactEmail;
        this.archived = archived;
        this.entityCode = entityCode;
        this.createdAt = createdAt;
        this.threshold = threshold;
        this.glAccount = glAccount;
        this.timezone = timezone;
        this.fiscalPeriod = fiscalPeriod;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public boolean isArchived() {
        return archived;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public void setEntityCode(String entityCode) {
        this.entityCode = entityCode;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public double getThreshold() {
        return threshold;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public String getTimezone() {
        return timezone;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public AllocationDigestStatus getStatus() {
        return status;
    }

    public void setStatus(AllocationDigestStatus status) {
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

    public boolean canMoveTo(AllocationDigestStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == AllocationDigestStatus.SCHEDULED || next == AllocationDigestStatus.IN_PROGRESS;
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
                return next == AllocationDigestStatus.CANCELLED;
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

    public void moveTo(AllocationDigestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("allocation digest %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public double effectiveValue() {
        return Math.round((double) quantity * threshold * 100.0) / 100.0;
    }

    public AllocationDigest copy() {
        return new AllocationDigest(
                code,
                title,
                quantity,
                contactEmail,
                archived,
                entityCode,
                createdAt,
                threshold,
                glAccount,
                timezone,
                fiscalPeriod,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
