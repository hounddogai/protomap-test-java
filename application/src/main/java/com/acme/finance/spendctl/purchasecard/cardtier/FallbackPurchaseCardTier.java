package com.acme.finance.spendctl.purchasecard.cardtier;

import com.acme.finance.kit.text.Text;

/** A fallback purchase card tier as the purchase card team keeps it. */
public final class FallbackPurchaseCardTier {
    private String code;
    private String label;
    private int updatedAt;
    private final String unit;
    private double minimum;
    private String contactEmail;
    private final double approvalLimit;
    private final String entityCode;
    private final String region;
    private final String reviewer;
    private final String costCenter;
    private FallbackPurchaseCardTierStatus status;

    public FallbackPurchaseCardTier(
            String code,
            String label,
            int updatedAt,
            String unit,
            double minimum,
            String contactEmail,
            double approvalLimit,
            String entityCode,
            String region,
            String reviewer,
            String costCenter,
            FallbackPurchaseCardTierStatus status) {
        this.code = code;
        this.label = label;
        this.updatedAt = updatedAt;
        this.unit = unit;
        this.minimum = minimum;
        this.contactEmail = contactEmail;
        this.approvalLimit = approvalLimit;
        this.entityCode = entityCode;
        this.region = region;
        this.reviewer = reviewer;
        this.costCenter = costCenter;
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

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public String getUnit() {
        return unit;
    }

    public double getMinimum() {
        return minimum;
    }

    public void setMinimum(double minimum) {
        this.minimum = minimum;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public void setContactEmail(String contactEmail) {
        this.contactEmail = contactEmail;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public String getRegion() {
        return region;
    }

    public String getReviewer() {
        return reviewer;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public FallbackPurchaseCardTierStatus getStatus() {
        return status;
    }

    public void setStatus(FallbackPurchaseCardTierStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case EXPIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(FallbackPurchaseCardTierStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case GRANTED, REVOKED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case REVOKED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(FallbackPurchaseCardTierStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("fallback purchase card tier %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double projectedTotal() {
        return Math.round(((double) updatedAt + minimum) * 100.0) / 100.0;
    }

    public FallbackPurchaseCardTier copy() {
        return new FallbackPurchaseCardTier(
                code,
                label,
                updatedAt,
                unit,
                minimum,
                contactEmail,
                approvalLimit,
                entityCode,
                region,
                reviewer,
                costCenter,
                status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
