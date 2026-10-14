package com.acme.finance.credit.covenant.target;

import com.acme.finance.kit.text.Text;

/** One covenant reservation, with what the planners need to act on it. */
public final class CovenantReservation {
    private final String code;
    private final String name;
    private final int limit;
    private final String ledgerCode;
    private final String category;
    private final String timezone;
    private CovenantReservationStatus status;

    public CovenantReservation(
            String code,
            String name,
            int limit,
            String ledgerCode,
            String category,
            String timezone,
            CovenantReservationStatus status) {
        this.code = code;
        this.name = name;
        this.limit = limit;
        this.ledgerCode = ledgerCode;
        this.category = category;
        this.timezone = timezone;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getLimit() {
        return limit;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public String getCategory() {
        return category;
    }

    public String getTimezone() {
        return timezone;
    }

    public CovenantReservationStatus getStatus() {
        return status;
    }

    public void setStatus(CovenantReservationStatus status) {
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

    public boolean canMoveTo(CovenantReservationStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == CovenantReservationStatus.GRANTED;
            }
            case GRANTED -> {
                switch (next) {
                    case REVOKED -> {
                        return true;
                    }
                }
                return false;
            }
            case REVOKED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(CovenantReservationStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("covenant reservation %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public double measuredValue() {
        return (double) limit;
    }

    public CovenantReservation copy() {
        return new CovenantReservation(code, name, limit, ledgerCode, category, timezone, status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
