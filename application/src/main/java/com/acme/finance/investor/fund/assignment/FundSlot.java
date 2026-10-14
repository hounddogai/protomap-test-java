package com.acme.finance.investor.fund.assignment;

import com.acme.finance.kit.text.Text;

/** One fund slot, with what the planners need to act on it. */
public final class FundSlot {
    private String code;
    private String name;
    private int endsAt;
    private String currency;
    private final int sequence;
    private FundSlotStatus status;

    public FundSlot(String code, String name, int endsAt, String currency, int sequence, FundSlotStatus status) {
        this.code = code;
        this.name = name;
        this.endsAt = endsAt;
        this.currency = currency;
        this.sequence = sequence;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public int getSequence() {
        return sequence;
    }

    public FundSlotStatus getStatus() {
        return status;
    }

    public void setStatus(FundSlotStatus status) {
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

    public boolean canMoveTo(FundSlotStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == FundSlotStatus.APPROVED;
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

    public void moveTo(FundSlotStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("fund slot %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public double projectedExposure() {
        return Math.round((double) endsAt * (double) sequence * 100.0) / 100.0;
    }

    public FundSlot copy() {
        return new FundSlot(code, name, endsAt, currency, sequence, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
