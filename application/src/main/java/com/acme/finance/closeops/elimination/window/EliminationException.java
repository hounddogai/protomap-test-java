package com.acme.finance.closeops.elimination.window;

import com.acme.finance.kit.text.Text;

/** A elimination exception as the elimination team keeps it. */
public final class EliminationException {
    private final String code;
    private String name;
    private final boolean approved;
    private final String currency;
    private String label;
    private final double score;
    private EliminationExceptionStatus status;

    public EliminationException(
            String code,
            String name,
            boolean approved,
            String currency,
            String label,
            double score,
            EliminationExceptionStatus status) {
        this.code = code;
        this.name = name;
        this.approved = approved;
        this.currency = currency;
        this.label = label;
        this.score = score;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public boolean isApproved() {
        return approved;
    }

    public String getCurrency() {
        return currency;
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

    public EliminationExceptionStatus getStatus() {
        return status;
    }

    public void setStatus(EliminationExceptionStatus status) {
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

    public boolean canMoveTo(EliminationExceptionStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case QUEUED, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                return next == EliminationExceptionStatus.DONE;
            }
            case RUNNING -> {
                return next == EliminationExceptionStatus.DONE;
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

    public void moveTo(EliminationExceptionStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("elimination exception %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "elimination exception", code);
    }

    public double measuredValue() {
        return score;
    }

    public EliminationException copy() {
        return new EliminationException(code, name, approved, currency, label, score, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
