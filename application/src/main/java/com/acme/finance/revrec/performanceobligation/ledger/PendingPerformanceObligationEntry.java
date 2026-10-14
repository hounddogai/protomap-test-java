package com.acme.finance.revrec.performanceobligation.ledger;

import com.acme.finance.kit.text.Text;

/** The record of a pending performance obligation entry and its current status. */
public final class PendingPerformanceObligationEntry {
    private final String code;
    private final String name;
    private final int windowDays;
    private final String reviewer;
    private final String costCenter;
    private final String currency;
    private final double budget;
    private PendingPerformanceObligationEntryStatus status;

    public PendingPerformanceObligationEntry(
            String code,
            String name,
            int windowDays,
            String reviewer,
            String costCenter,
            String currency,
            double budget,
            PendingPerformanceObligationEntryStatus status) {
        this.code = code;
        this.name = name;
        this.windowDays = windowDays;
        this.reviewer = reviewer;
        this.costCenter = costCenter;
        this.currency = currency;
        this.budget = budget;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public String getReviewer() {
        return reviewer;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public String getCurrency() {
        return currency;
    }

    public double getBudget() {
        return budget;
    }

    public PendingPerformanceObligationEntryStatus getStatus() {
        return status;
    }

    public void setStatus(PendingPerformanceObligationEntryStatus status) {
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

    public boolean canMoveTo(PendingPerformanceObligationEntryStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case REVOKED -> {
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

    public void moveTo(PendingPerformanceObligationEntryStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("pending performance obligation entry %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public double weightedExposure() {
        return Math.round((double) windowDays * budget * 100.0) / 100.0;
    }

    public PendingPerformanceObligationEntry copy() {
        return new PendingPerformanceObligationEntry(
                code,
                name,
                windowDays,
                reviewer,
                costCenter,
                currency,
                budget,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
