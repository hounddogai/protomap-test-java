package com.acme.finance.closeops.journal.journalpolicy;

import com.acme.finance.kit.text.Text;

/** A weighted journal policy. Its code is unique within a tenant. */
public final class WeightedJournalPolicy {
    private final String code;
    private String title;
    private double rate;
    private final String checksum;
    private int valueDate;
    private WeightedJournalPolicyStatus status;

    public WeightedJournalPolicy(
            String code,
            String title,
            double rate,
            String checksum,
            int valueDate,
            WeightedJournalPolicyStatus status) {
        this.code = code;
        this.title = title;
        this.rate = rate;
        this.checksum = checksum;
        this.valueDate = valueDate;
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

    public double getRate() {
        return rate;
    }

    public void setRate(double rate) {
        this.rate = rate;
    }

    public String getChecksum() {
        return checksum;
    }

    public int getValueDate() {
        return valueDate;
    }

    public void setValueDate(int valueDate) {
        this.valueDate = valueDate;
    }

    public WeightedJournalPolicyStatus getStatus() {
        return status;
    }

    public void setStatus(WeightedJournalPolicyStatus status) {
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

    public boolean canMoveTo(WeightedJournalPolicyStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case DRAINING -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                return next == WeightedJournalPolicyStatus.READY;
            }
            case READY -> {
                switch (next) {
                    case DRAINING -> {
                        return true;
                    }
                }
                return false;
            }
            case DRAINING -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(WeightedJournalPolicyStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("weighted journal policy %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public double netVolume() {
        return Math.round(((double) valueDate + rate) * 100.0) / 100.0;
    }

    public WeightedJournalPolicy copy() {
        return new WeightedJournalPolicy(code, title, rate, checksum, valueDate, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
