package com.acme.finance.closeops.consolidation.metric;

import com.acme.finance.kit.text.Text;

/** The record of a strict consolidation profile and its current status. */
public final class StrictConsolidationProfile {
    private final String code;
    private final String label;
    private final int retries;
    private final String contactEmail;
    private final String ledgerCode;
    private final double budget;
    private final double exposure;
    private final String notes;
    private final int graceDays;
    private final String region;
    private final double margin;
    private StrictConsolidationProfileStatus status;

    public StrictConsolidationProfile(
            String code,
            String label,
            int retries,
            String contactEmail,
            String ledgerCode,
            double budget,
            double exposure,
            String notes,
            int graceDays,
            String region,
            double margin,
            StrictConsolidationProfileStatus status) {
        this.code = code;
        this.label = label;
        this.retries = retries;
        this.contactEmail = contactEmail;
        this.ledgerCode = ledgerCode;
        this.budget = budget;
        this.exposure = exposure;
        this.notes = notes;
        this.graceDays = graceDays;
        this.region = region;
        this.margin = margin;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public int getRetries() {
        return retries;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public double getBudget() {
        return budget;
    }

    public double getExposure() {
        return exposure;
    }

    public String getNotes() {
        return notes;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public String getRegion() {
        return region;
    }

    public double getMargin() {
        return margin;
    }

    public StrictConsolidationProfileStatus getStatus() {
        return status;
    }

    public void setStatus(StrictConsolidationProfileStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case WITHDRAWN -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(StrictConsolidationProfileStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case APPROVED, REJECTED -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case REJECTED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(StrictConsolidationProfileStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("strict consolidation profile %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double netExposure() {
        return Math.round(((double) graceDays - exposure) * 100.0) / 100.0;
    }

    public StrictConsolidationProfile copy() {
        return new StrictConsolidationProfile(
                code,
                label,
                retries,
                contactEmail,
                ledgerCode,
                budget,
                exposure,
                notes,
                graceDays,
                region,
                margin,
                status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
