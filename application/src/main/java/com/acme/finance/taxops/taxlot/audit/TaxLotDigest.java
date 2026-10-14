package com.acme.finance.taxops.taxlot.audit;

import com.acme.finance.kit.text.Text;

/** A tax lot digest as the tax lot team keeps it. */
public final class TaxLotDigest {
    private String code;
    private String name;
    private final int retries;
    private final String timezone;
    private double minimum;
    private TaxLotDigestStatus status;

    public TaxLotDigest(
            String code,
            String name,
            int retries,
            String timezone,
            double minimum,
            TaxLotDigestStatus status) {
        this.code = code;
        this.name = name;
        this.retries = retries;
        this.timezone = timezone;
        this.minimum = minimum;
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

    public int getRetries() {
        return retries;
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

    public TaxLotDigestStatus getStatus() {
        return status;
    }

    public void setStatus(TaxLotDigestStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CLOSED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(TaxLotDigestStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case PENDING, SUSPENDED -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                return next == TaxLotDigestStatus.ACTIVE || next == TaxLotDigestStatus.SUSPENDED;
            }
            case ACTIVE -> {
                switch (next) {
                    case SUSPENDED -> {
                        return true;
                    }
                }
                return false;
            }
            case SUSPENDED -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(TaxLotDigestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("tax lot digest %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public double netLoad() {
        return Math.round(((double) retries - minimum) * 100.0) / 100.0;
    }

    public TaxLotDigest copy() {
        return new TaxLotDigest(code, name, retries, timezone, minimum, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
