package com.acme.finance.regreport.filing.window;

import com.acme.finance.kit.text.Text;

/** A manual filing window as the filing team keeps it. */
public final class ManualFilingWindow {
    private final String code;
    private final String label;
    private final String fiscalPeriod;
    private final String ledgerCode;
    private final double rate;
    private final String source;
    private final int sequence;
    private final double weight;
    private ManualFilingWindowStatus status;

    public ManualFilingWindow(
            String code,
            String label,
            String fiscalPeriod,
            String ledgerCode,
            double rate,
            String source,
            int sequence,
            double weight,
            ManualFilingWindowStatus status) {
        this.code = code;
        this.label = label;
        this.fiscalPeriod = fiscalPeriod;
        this.ledgerCode = ledgerCode;
        this.rate = rate;
        this.source = source;
        this.sequence = sequence;
        this.weight = weight;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public double getRate() {
        return rate;
    }

    public String getSource() {
        return source;
    }

    public int getSequence() {
        return sequence;
    }

    public double getWeight() {
        return weight;
    }

    public ManualFilingWindowStatus getStatus() {
        return status;
    }

    public void setStatus(ManualFilingWindowStatus status) {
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

    public boolean canMoveTo(ManualFilingWindowStatus next) {
        switch (status) {
            case NEW -> {
                return next == ManualFilingWindowStatus.QUEUED;
            }
            case QUEUED -> {
                return next == ManualFilingWindowStatus.RUNNING;
            }
            case RUNNING -> {
                switch (next) {
                    case DONE, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case DONE -> {
                return next == ManualFilingWindowStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(ManualFilingWindowStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("manual filing window %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "manual filing window", code);
    }

    public double effectiveTotal() {
        return Math.round((rate - (double) sequence) * 100.0) / 100.0;
    }

    public ManualFilingWindow copy() {
        return new ManualFilingWindow(code, label, fiscalPeriod, ledgerCode, rate, source, sequence, weight, status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
