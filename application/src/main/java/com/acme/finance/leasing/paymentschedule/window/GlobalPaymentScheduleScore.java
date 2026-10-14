package com.acme.finance.leasing.paymentschedule.window;

import com.acme.finance.kit.text.Text;

/** A global payment schedule score as the payment schedule team keeps it. */
public final class GlobalPaymentScheduleScore {
    private String code;
    private final String label;
    private String locale;
    private int sequence;
    private int revision;
    private double taxRate;
    private GlobalPaymentScheduleScoreStatus status;

    public GlobalPaymentScheduleScore(
            String code,
            String label,
            String locale,
            int sequence,
            int revision,
            double taxRate,
            GlobalPaymentScheduleScoreStatus status) {
        this.code = code;
        this.label = label;
        this.locale = locale;
        this.sequence = sequence;
        this.revision = revision;
        this.taxRate = taxRate;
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

    public String getLocale() {
        return locale;
    }

    public void setLocale(String locale) {
        this.locale = locale;
    }

    public int getSequence() {
        return sequence;
    }

    public void setSequence(int sequence) {
        this.sequence = sequence;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public void setTaxRate(double taxRate) {
        this.taxRate = taxRate;
    }

    public GlobalPaymentScheduleScoreStatus getStatus() {
        return status;
    }

    public void setStatus(GlobalPaymentScheduleScoreStatus status) {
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

    public boolean canMoveTo(GlobalPaymentScheduleScoreStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case READY, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                return next == GlobalPaymentScheduleScoreStatus.READY || next == GlobalPaymentScheduleScoreStatus.STOPPED;
            }
            case READY -> {
                return next == GlobalPaymentScheduleScoreStatus.DRAINING || next == GlobalPaymentScheduleScoreStatus.STOPPED;
            }
            case DRAINING -> {
                return next == GlobalPaymentScheduleScoreStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(GlobalPaymentScheduleScoreStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("global payment schedule score %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double effectiveExposure() {
        return Math.round(taxRate * (double) sequence * 100.0) / 100.0;
    }

    public GlobalPaymentScheduleScore copy() {
        return new GlobalPaymentScheduleScore(code, label, locale, sequence, revision, taxRate, status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
