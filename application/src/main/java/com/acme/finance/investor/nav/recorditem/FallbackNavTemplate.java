package com.acme.finance.investor.nav.recorditem;

import com.acme.finance.kit.text.Text;

/** One fallback nav template, with what the planners need to act on it. */
public final class FallbackNavTemplate {
    private final String code;
    private String title;
    private String currency;
    private final double rate;
    private String entityCode;
    private int sequence;
    private FallbackNavTemplateStatus status;

    public FallbackNavTemplate(
            String code,
            String title,
            String currency,
            double rate,
            String entityCode,
            int sequence,
            FallbackNavTemplateStatus status) {
        this.code = code;
        this.title = title;
        this.currency = currency;
        this.rate = rate;
        this.entityCode = entityCode;
        this.sequence = sequence;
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

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public double getRate() {
        return rate;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public void setEntityCode(String entityCode) {
        this.entityCode = entityCode;
    }

    public int getSequence() {
        return sequence;
    }

    public void setSequence(int sequence) {
        this.sequence = sequence;
    }

    public FallbackNavTemplateStatus getStatus() {
        return status;
    }

    public void setStatus(FallbackNavTemplateStatus status) {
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

    public boolean canMoveTo(FallbackNavTemplateStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case RUNNING -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                return next == FallbackNavTemplateStatus.DONE || next == FallbackNavTemplateStatus.FAILED;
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

    public void moveTo(FallbackNavTemplateStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("fallback nav template %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public double projectedVolume() {
        return Math.round((rate - (double) sequence) * 100.0) / 100.0;
    }

    public FallbackNavTemplate copy() {
        return new FallbackNavTemplate(code, title, currency, rate, entityCode, sequence, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
