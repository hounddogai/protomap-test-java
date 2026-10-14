package com.acme.finance.closeops.accrual.slot;

import com.acme.finance.kit.text.Text;

/** A tiered accrual claim. Its code is unique within a tenant. */
public final class TieredAccrualClaim {
    private final String code;
    private String name;
    private final String glAccount;
    private final int sequence;
    private final int quantity;
    private final String currency;
    private final int windowDays;
    private final String timezone;
    private double minimum;
    private int startsAt;
    private final boolean active;
    private TieredAccrualClaimStatus status;

    public TieredAccrualClaim(
            String code,
            String name,
            String glAccount,
            int sequence,
            int quantity,
            String currency,
            int windowDays,
            String timezone,
            double minimum,
            int startsAt,
            boolean active,
            TieredAccrualClaimStatus status) {
        this.code = code;
        this.name = name;
        this.glAccount = glAccount;
        this.sequence = sequence;
        this.quantity = quantity;
        this.currency = currency;
        this.windowDays = windowDays;
        this.timezone = timezone;
        this.minimum = minimum;
        this.startsAt = startsAt;
        this.active = active;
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

    public String getGlAccount() {
        return glAccount;
    }

    public int getSequence() {
        return sequence;
    }

    public int getQuantity() {
        return quantity;
    }

    public String getCurrency() {
        return currency;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public String getTimezone() {
        return timezone;
    }

    public double getMinimum() {
        return minimum;
    }

    public void setMinimum(double minimum) {
        this.minimum = minimum;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public boolean isActive() {
        return active;
    }

    public TieredAccrualClaimStatus getStatus() {
        return status;
    }

    public void setStatus(TieredAccrualClaimStatus status) {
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

    public boolean canMoveTo(TieredAccrualClaimStatus next) {
        switch (status) {
            case NEW -> {
                return next == TieredAccrualClaimStatus.FAILED;
            }
            case QUEUED -> {
                return next == TieredAccrualClaimStatus.FAILED;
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

    public void moveTo(TieredAccrualClaimStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("tiered accrual claim %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public double projectedLoad() {
        return Math.round(minimum * (double) startsAt * 100.0) / 100.0;
    }

    public TieredAccrualClaim copy() {
        return new TieredAccrualClaim(
                code,
                name,
                glAccount,
                sequence,
                quantity,
                currency,
                windowDays,
                timezone,
                minimum,
                startsAt,
                active,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
