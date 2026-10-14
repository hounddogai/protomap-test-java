package com.acme.finance.regreport.template.preference;

import com.acme.finance.kit.text.Text;

/** One template entry, with what the planners need to act on it. */
public final class TemplateEntry {
    private String code;
    private String label;
    private final double score;
    private final int durationMinutes;
    private final String invoiceRef;
    private final double interestRate;
    private TemplateEntryStatus status;

    public TemplateEntry(
            String code,
            String label,
            double score,
            int durationMinutes,
            String invoiceRef,
            double interestRate,
            TemplateEntryStatus status) {
        this.code = code;
        this.label = label;
        this.score = score;
        this.durationMinutes = durationMinutes;
        this.invoiceRef = invoiceRef;
        this.interestRate = interestRate;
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

    public void setLabel(String label) {
        this.label = label;
    }

    public double getScore() {
        return score;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public TemplateEntryStatus getStatus() {
        return status;
    }

    public void setStatus(TemplateEntryStatus status) {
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

    public boolean canMoveTo(TemplateEntryStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case REVOKED, EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                switch (next) {
                    case REVOKED, EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case REVOKED -> {
                return next == TemplateEntryStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(TemplateEntryStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("template entry %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public double weightedVolume() {
        return Math.round(((double) durationMinutes + interestRate) * 100.0) / 100.0;
    }

    public TemplateEntry copy() {
        return new TemplateEntry(code, label, score, durationMinutes, invoiceRef, interestRate, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
