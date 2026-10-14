package com.acme.finance.cashmgmt.liquidity.digest;

import com.acme.finance.kit.text.Text;

/** A primary liquidity digest. Its code is unique within a tenant. */
public final class PrimaryLiquidityDigest {
    private final String code;
    private final String name;
    private final String timezone;
    private final int valueDate;
    private final String contactEmail;
    private final boolean pinned;
    private PrimaryLiquidityDigestStatus status;

    public PrimaryLiquidityDigest(
            String code,
            String name,
            String timezone,
            int valueDate,
            String contactEmail,
            boolean pinned,
            PrimaryLiquidityDigestStatus status) {
        this.code = code;
        this.name = name;
        this.timezone = timezone;
        this.valueDate = valueDate;
        this.contactEmail = contactEmail;
        this.pinned = pinned;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getTimezone() {
        return timezone;
    }

    public int getValueDate() {
        return valueDate;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public boolean isPinned() {
        return pinned;
    }

    public PrimaryLiquidityDigestStatus getStatus() {
        return status;
    }

    public void setStatus(PrimaryLiquidityDigestStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case RETIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(PrimaryLiquidityDigestStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case PUBLISHED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                switch (next) {
                    case PUBLISHED -> {
                        return true;
                    }
                }
                return false;
            }
            case PUBLISHED -> {
                return next == PrimaryLiquidityDigestStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(PrimaryLiquidityDigestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("primary liquidity digest %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "primary liquidity digest", code);
    }

    public double measuredValue() {
        return (double) valueDate;
    }

    public PrimaryLiquidityDigest copy() {
        return new PrimaryLiquidityDigest(code, name, timezone, valueDate, contactEmail, pinned, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
