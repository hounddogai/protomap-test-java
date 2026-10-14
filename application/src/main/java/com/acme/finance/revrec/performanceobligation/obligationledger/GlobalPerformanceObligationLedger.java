package com.acme.finance.revrec.performanceobligation.obligationledger;

import com.acme.finance.kit.text.Text;

/** The record of a global performance obligation ledger and its current status. */
public final class GlobalPerformanceObligationLedger {
    private final String code;
    private String title;
    private String source;
    private double margin;
    private final int windowDays;
    private int revision;
    private GlobalPerformanceObligationLedgerStatus status;

    public GlobalPerformanceObligationLedger(
            String code,
            String title,
            String source,
            double margin,
            int windowDays,
            int revision,
            GlobalPerformanceObligationLedgerStatus status) {
        this.code = code;
        this.title = title;
        this.source = source;
        this.margin = margin;
        this.windowDays = windowDays;
        this.revision = revision;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public double getMargin() {
        return margin;
    }

    public void setMargin(double margin) {
        this.margin = margin;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public GlobalPerformanceObligationLedgerStatus getStatus() {
        return status;
    }

    public void setStatus(GlobalPerformanceObligationLedgerStatus status) {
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

    public boolean canMoveTo(GlobalPerformanceObligationLedgerStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case IN_PROGRESS, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                return next == GlobalPerformanceObligationLedgerStatus.IN_PROGRESS || next == GlobalPerformanceObligationLedgerStatus.COMPLETED;
            }
            case IN_PROGRESS -> {
                return next == GlobalPerformanceObligationLedgerStatus.COMPLETED || next == GlobalPerformanceObligationLedgerStatus.CANCELLED;
            }
            case COMPLETED -> {
                return next == GlobalPerformanceObligationLedgerStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(GlobalPerformanceObligationLedgerStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("global performance obligation ledger %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public double weightedValue() {
        return Math.round(((double) windowDays + margin) * 100.0) / 100.0;
    }

    public GlobalPerformanceObligationLedger copy() {
        return new GlobalPerformanceObligationLedger(code, title, source, margin, windowDays, revision, status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
