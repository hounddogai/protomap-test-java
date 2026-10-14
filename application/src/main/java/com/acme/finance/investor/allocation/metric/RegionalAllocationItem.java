package com.acme.finance.investor.allocation.metric;

import com.acme.finance.kit.text.Text;

/** The record of a regional allocation item and its current status. */
public final class RegionalAllocationItem {
    private final String code;
    private String name;
    private int retries;
    private final double maximum;
    private final double ceiling;
    private String source;
    private final double fxRate;
    private final double taxRate;
    private final double score;
    private String reviewer;
    private RegionalAllocationItemStatus status;

    public RegionalAllocationItem(
            String code,
            String name,
            int retries,
            double maximum,
            double ceiling,
            String source,
            double fxRate,
            double taxRate,
            double score,
            String reviewer,
            RegionalAllocationItemStatus status) {
        this.code = code;
        this.name = name;
        this.retries = retries;
        this.maximum = maximum;
        this.ceiling = ceiling;
        this.source = source;
        this.fxRate = fxRate;
        this.taxRate = taxRate;
        this.score = score;
        this.reviewer = reviewer;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getRetries() {
        return retries;
    }

    public void setRetries(int retries) {
        this.retries = retries;
    }

    public double getMaximum() {
        return maximum;
    }

    public double getCeiling() {
        return ceiling;
    }

    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public double getFxRate() {
        return fxRate;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public double getScore() {
        return score;
    }

    public String getReviewer() {
        return reviewer;
    }

    public void setReviewer(String reviewer) {
        this.reviewer = reviewer;
    }

    public RegionalAllocationItemStatus getStatus() {
        return status;
    }

    public void setStatus(RegionalAllocationItemStatus status) {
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

    public boolean canMoveTo(RegionalAllocationItemStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                switch (next) {
                    case IN_PROGRESS, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case COMPLETED -> {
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

    public void moveTo(RegionalAllocationItemStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("regional allocation item %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public double adjustedExposure() {
        return Math.round(taxRate * (double) retries * 100.0) / 100.0;
    }

    public RegionalAllocationItem copy() {
        return new RegionalAllocationItem(
                code,
                name,
                retries,
                maximum,
                ceiling,
                source,
                fxRate,
                taxRate,
                score,
                reviewer,
                status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
