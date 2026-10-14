package com.acme.finance.closeops.reconciliation.reconciliationmilestone;

import com.acme.finance.kit.text.Text;

/** The record of a fallback reconciliation draft and its current status. */
public final class FallbackReconciliationDraft {
    private final String code;
    private String label;
    private final int windowDays;
    private final String country;
    private double exposure;
    private final double interestRate;
    private FallbackReconciliationDraftStatus status;

    public FallbackReconciliationDraft(
            String code,
            String label,
            int windowDays,
            String country,
            double exposure,
            double interestRate,
            FallbackReconciliationDraftStatus status) {
        this.code = code;
        this.label = label;
        this.windowDays = windowDays;
        this.country = country;
        this.exposure = exposure;
        this.interestRate = interestRate;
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

    public int getWindowDays() {
        return windowDays;
    }

    public String getCountry() {
        return country;
    }

    public double getExposure() {
        return exposure;
    }

    public void setExposure(double exposure) {
        this.exposure = exposure;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public FallbackReconciliationDraftStatus getStatus() {
        return status;
    }

    public void setStatus(FallbackReconciliationDraftStatus status) {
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

    public boolean canMoveTo(FallbackReconciliationDraftStatus next) {
        switch (status) {
            case OPEN -> {
                return next == FallbackReconciliationDraftStatus.RESOLVED;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case RESOLVED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                return next == FallbackReconciliationDraftStatus.REOPENED || next == FallbackReconciliationDraftStatus.ARCHIVED;
            }
            case REOPENED -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(FallbackReconciliationDraftStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("fallback reconciliation draft %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "fallback reconciliation draft", code);
    }

    public double netLoad() {
        return Math.round(((double) windowDays - interestRate) * 100.0) / 100.0;
    }

    public FallbackReconciliationDraft copy() {
        return new FallbackReconciliationDraft(code, label, windowDays, country, exposure, interestRate, status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
