package com.acme.finance.taxops.nexus.schedule;

import com.acme.finance.kit.text.Text;

/** A pending nexus mapping as the nexus team keeps it. */
public final class PendingNexusMapping {
    private final String code;
    private final String label;
    private final double taxRate;
    private final double approvalLimit;
    private final String externalRef;
    private final double threshold;
    private final String reviewer;
    private final String region;
    private final double margin;
    private final double discount;
    private final double principal;
    private PendingNexusMappingStatus status;

    public PendingNexusMapping(
            String code,
            String label,
            double taxRate,
            double approvalLimit,
            String externalRef,
            double threshold,
            String reviewer,
            String region,
            double margin,
            double discount,
            double principal,
            PendingNexusMappingStatus status) {
        this.code = code;
        this.label = label;
        this.taxRate = taxRate;
        this.approvalLimit = approvalLimit;
        this.externalRef = externalRef;
        this.threshold = threshold;
        this.reviewer = reviewer;
        this.region = region;
        this.margin = margin;
        this.discount = discount;
        this.principal = principal;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public double getThreshold() {
        return threshold;
    }

    public String getReviewer() {
        return reviewer;
    }

    public String getRegion() {
        return region;
    }

    public double getMargin() {
        return margin;
    }

    public double getDiscount() {
        return discount;
    }

    public double getPrincipal() {
        return principal;
    }

    public PendingNexusMappingStatus getStatus() {
        return status;
    }

    public void setStatus(PendingNexusMappingStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case STOPPED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(PendingNexusMappingStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                return next == PendingNexusMappingStatus.DRAINING;
            }
            case DRAINING -> {
                return next == PendingNexusMappingStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(PendingNexusMappingStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("pending nexus mapping %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "pending nexus mapping", code);
    }

    public double adjustedTotal() {
        return Math.round((taxRate - discount) * 100.0) / 100.0;
    }

    public PendingNexusMapping copy() {
        return new PendingNexusMapping(
                code,
                label,
                taxRate,
                approvalLimit,
                externalRef,
                threshold,
                reviewer,
                region,
                margin,
                discount,
                principal,
                status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
