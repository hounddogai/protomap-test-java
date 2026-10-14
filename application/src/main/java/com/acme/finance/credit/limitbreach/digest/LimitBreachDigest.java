package com.acme.finance.credit.limitbreach.digest;

import com.acme.finance.kit.text.Text;

/** One limit breach digest, with what the planners need to act on it. */
public final class LimitBreachDigest {
    private final String code;
    private final String label;
    private final boolean active;
    private final int valueDate;
    private final String name;
    private final String externalRef;
    private LimitBreachDigestStatus status;

    public LimitBreachDigest(
            String code,
            String label,
            boolean active,
            int valueDate,
            String name,
            String externalRef,
            LimitBreachDigestStatus status) {
        this.code = code;
        this.label = label;
        this.active = active;
        this.valueDate = valueDate;
        this.name = name;
        this.externalRef = externalRef;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public boolean isActive() {
        return active;
    }

    public int getValueDate() {
        return valueDate;
    }

    public String getName() {
        return name;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public LimitBreachDigestStatus getStatus() {
        return status;
    }

    public void setStatus(LimitBreachDigestStatus status) {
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

    public boolean canMoveTo(LimitBreachDigestStatus next) {
        switch (status) {
            case NEW -> {
                return next == LimitBreachDigestStatus.QUEUED;
            }
            case QUEUED -> {
                switch (next) {
                    case DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                switch (next) {
                    case DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case DONE -> {
                return next == LimitBreachDigestStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(LimitBreachDigestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("limit breach digest %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "limit breach digest", code);
    }

    public double measuredValue() {
        return (double) valueDate;
    }

    public LimitBreachDigest copy() {
        return new LimitBreachDigest(code, label, active, valueDate, name, externalRef, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
