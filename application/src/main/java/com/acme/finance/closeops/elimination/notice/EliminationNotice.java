package com.acme.finance.closeops.elimination.notice;

import com.acme.finance.kit.text.Text;

/** One elimination notice, with what the planners need to act on it. */
public final class EliminationNotice {
    private final String code;
    private final String label;
    private final double principal;
    private final double amount;
    private final double margin;
    private EliminationNoticeStatus status;

    public EliminationNotice(
            String code,
            String label,
            double principal,
            double amount,
            double margin,
            EliminationNoticeStatus status) {
        this.code = code;
        this.label = label;
        this.principal = principal;
        this.amount = amount;
        this.margin = margin;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public double getPrincipal() {
        return principal;
    }

    public double getAmount() {
        return amount;
    }

    public double getMargin() {
        return margin;
    }

    public EliminationNoticeStatus getStatus() {
        return status;
    }

    public void setStatus(EliminationNoticeStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case ARCHIVED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(EliminationNoticeStatus next) {
        switch (status) {
            case OPEN -> {
                return next == EliminationNoticeStatus.IN_REVIEW;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case RESOLVED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                switch (next) {
                    case REOPENED -> {
                        return true;
                    }
                }
                return false;
            }
            case REOPENED -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(EliminationNoticeStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("elimination notice %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double projectedVolume() {
        return Math.round((amount - principal) * 100.0) / 100.0;
    }

    public EliminationNotice copy() {
        return new EliminationNotice(code, label, principal, amount, margin, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
