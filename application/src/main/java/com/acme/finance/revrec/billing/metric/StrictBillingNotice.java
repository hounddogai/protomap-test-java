package com.acme.finance.revrec.billing.metric;

import com.acme.finance.kit.text.Text;

/** The record of a strict billing notice and its current status. */
public final class StrictBillingNotice {
    private final String code;
    private final String label;
    private final String ledgerCode;
    private final int graceDays;
    private final double ratio;
    private StrictBillingNoticeStatus status;

    public StrictBillingNotice(
            String code,
            String label,
            String ledgerCode,
            int graceDays,
            double ratio,
            StrictBillingNoticeStatus status) {
        this.code = code;
        this.label = label;
        this.ledgerCode = ledgerCode;
        this.graceDays = graceDays;
        this.ratio = ratio;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public double getRatio() {
        return ratio;
    }

    public StrictBillingNoticeStatus getStatus() {
        return status;
    }

    public void setStatus(StrictBillingNoticeStatus status) {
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

    public boolean canMoveTo(StrictBillingNoticeStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case REJECTED, WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case REJECTED -> {
                return next == StrictBillingNoticeStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(StrictBillingNoticeStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("strict billing notice %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double projectedLoad() {
        return Math.round(((double) graceDays - ratio) * 100.0) / 100.0;
    }

    public StrictBillingNotice copy() {
        return new StrictBillingNotice(code, label, ledgerCode, graceDays, ratio, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
