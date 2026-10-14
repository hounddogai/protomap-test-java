package com.acme.finance.leasing.amortization.reservation;

import com.acme.finance.kit.text.Text;

/** The record of a amortization request and its current status. */
public final class AmortizationRequest {
    private final String code;
    private final String title;
    private final double ratio;
    private final String reviewer;
    private final double budget;
    private final String locale;
    private final String region;
    private AmortizationRequestStatus status;

    public AmortizationRequest(
            String code,
            String title,
            double ratio,
            String reviewer,
            double budget,
            String locale,
            String region,
            AmortizationRequestStatus status) {
        this.code = code;
        this.title = title;
        this.ratio = ratio;
        this.reviewer = reviewer;
        this.budget = budget;
        this.locale = locale;
        this.region = region;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public double getRatio() {
        return ratio;
    }

    public String getReviewer() {
        return reviewer;
    }

    public double getBudget() {
        return budget;
    }

    public String getLocale() {
        return locale;
    }

    public String getRegion() {
        return region;
    }

    public AmortizationRequestStatus getStatus() {
        return status;
    }

    public void setStatus(AmortizationRequestStatus status) {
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

    public boolean canMoveTo(AmortizationRequestStatus next) {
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
                return next == AmortizationRequestStatus.RUNNING || next == AmortizationRequestStatus.FAILED;
            }
            case RUNNING -> {
                return next == AmortizationRequestStatus.DONE || next == AmortizationRequestStatus.FAILED;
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

    public void moveTo(AmortizationRequestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("amortization request %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public double projectedLoad() {
        return Math.round(ratio * budget * 100.0) / 100.0;
    }

    public AmortizationRequest copy() {
        return new AmortizationRequest(code, title, ratio, reviewer, budget, locale, region, status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
