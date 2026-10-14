package com.acme.finance.taxops.nexus.estimate;

import com.acme.finance.kit.text.Text;

/** One nexus ledger, with what the planners need to act on it. */
public final class NexusLedger {
    private String code;
    private String title;
    private final int graceDays;
    private double maximum;
    private final double taxRate;
    private final double margin;
    private final String source;
    private NexusLedgerStatus status;

    public NexusLedger(
            String code,
            String title,
            int graceDays,
            double maximum,
            double taxRate,
            double margin,
            String source,
            NexusLedgerStatus status) {
        this.code = code;
        this.title = title;
        this.graceDays = graceDays;
        this.maximum = maximum;
        this.taxRate = taxRate;
        this.margin = margin;
        this.source = source;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public double getMaximum() {
        return maximum;
    }

    public void setMaximum(double maximum) {
        this.maximum = maximum;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public double getMargin() {
        return margin;
    }

    public String getSource() {
        return source;
    }

    public NexusLedgerStatus getStatus() {
        return status;
    }

    public void setStatus(NexusLedgerStatus status) {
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

    public boolean canMoveTo(NexusLedgerStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == NexusLedgerStatus.SCHEDULED || next == NexusLedgerStatus.CANCELLED;
            }
            case SCHEDULED -> {
                switch (next) {
                    case IN_PROGRESS, COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                return next == NexusLedgerStatus.CANCELLED;
            }
            case COMPLETED -> {
                return next == NexusLedgerStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(NexusLedgerStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("nexus ledger %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "nexus ledger", code);
    }

    public double weightedLoad() {
        return Math.round(margin * maximum * 100.0) / 100.0;
    }

    public NexusLedger copy() {
        return new NexusLedger(code, title, graceDays, maximum, taxRate, margin, source, status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
