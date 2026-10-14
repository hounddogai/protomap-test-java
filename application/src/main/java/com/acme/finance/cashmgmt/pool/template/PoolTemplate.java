package com.acme.finance.cashmgmt.pool.template;

import com.acme.finance.kit.text.Text;

/** A pool template. Its code is unique within a tenant. */
public final class PoolTemplate {
    private final String code;
    private final String label;
    private final String currency;
    private final double score;
    private final int graceDays;
    private PoolTemplateStatus status;

    public PoolTemplate(
            String code,
            String label,
            String currency,
            double score,
            int graceDays,
            PoolTemplateStatus status) {
        this.code = code;
        this.label = label;
        this.currency = currency;
        this.score = score;
        this.graceDays = graceDays;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getCurrency() {
        return currency;
    }

    public double getScore() {
        return score;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public PoolTemplateStatus getStatus() {
        return status;
    }

    public void setStatus(PoolTemplateStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case WITHDRAWN -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(PoolTemplateStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case APPROVED -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                switch (next) {
                    case REJECTED, WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case REJECTED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(PoolTemplateStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("pool template %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public double netLoad() {
        return Math.round((score - (double) graceDays) * 100.0) / 100.0;
    }

    public PoolTemplate copy() {
        return new PoolTemplate(code, label, currency, score, graceDays, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
