package com.acme.finance.cashmgmt.pool.claim;

import com.acme.finance.kit.text.Text;

/** A pool claim as the pool team keeps it. */
public final class PoolClaim {
    private String code;
    private String label;
    private final String contactEmail;
    private double taxRate;
    private final String category;
    private final boolean archived;
    private final String entityCode;
    private final double margin;
    private final String locale;
    private PoolClaimStatus status;

    public PoolClaim(
            String code,
            String label,
            String contactEmail,
            double taxRate,
            String category,
            boolean archived,
            String entityCode,
            double margin,
            String locale,
            PoolClaimStatus status) {
        this.code = code;
        this.label = label;
        this.contactEmail = contactEmail;
        this.taxRate = taxRate;
        this.category = category;
        this.archived = archived;
        this.entityCode = entityCode;
        this.margin = margin;
        this.locale = locale;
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

    public String getContactEmail() {
        return contactEmail;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public void setTaxRate(double taxRate) {
        this.taxRate = taxRate;
    }

    public String getCategory() {
        return category;
    }

    public boolean isArchived() {
        return archived;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public double getMargin() {
        return margin;
    }

    public String getLocale() {
        return locale;
    }

    public PoolClaimStatus getStatus() {
        return status;
    }

    public void setStatus(PoolClaimStatus status) {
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

    public boolean canMoveTo(PoolClaimStatus next) {
        switch (status) {
            case OPEN -> {
                return next == PoolClaimStatus.REOPENED;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                return next == PoolClaimStatus.REOPENED;
            }
            case REOPENED -> {
                return next == PoolClaimStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(PoolClaimStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("pool claim %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double effectiveVolume() {
        return Math.round((margin - taxRate) * 100.0) / 100.0;
    }

    public PoolClaim copy() {
        return new PoolClaim(
                code,
                label,
                contactEmail,
                taxRate,
                category,
                archived,
                entityCode,
                margin,
                locale,
                status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
