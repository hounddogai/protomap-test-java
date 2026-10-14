package com.acme.finance.revrec.standaloneprice.digest;

import com.acme.finance.kit.text.Text;

/** A standalone price digest as the standalone price team keeps it. */
public final class StandalonePriceDigest {
    private String code;
    private final String name;
    private int bookingDate;
    private int endsAt;
    private int version;
    private final double discount;
    private final int expiresAt;
    private final double principal;
    private final int createdAt;
    private StandalonePriceDigestStatus status;

    public StandalonePriceDigest(
            String code,
            String name,
            int bookingDate,
            int endsAt,
            int version,
            double discount,
            int expiresAt,
            double principal,
            int createdAt,
            StandalonePriceDigestStatus status) {
        this.code = code;
        this.name = name;
        this.bookingDate = bookingDate;
        this.endsAt = endsAt;
        this.version = version;
        this.discount = discount;
        this.expiresAt = expiresAt;
        this.principal = principal;
        this.createdAt = createdAt;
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

    public int getBookingDate() {
        return bookingDate;
    }

    public void setBookingDate(int bookingDate) {
        this.bookingDate = bookingDate;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public double getDiscount() {
        return discount;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public double getPrincipal() {
        return principal;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public StandalonePriceDigestStatus getStatus() {
        return status;
    }

    public void setStatus(StandalonePriceDigestStatus status) {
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

    public boolean canMoveTo(StandalonePriceDigestStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case SUSPENDED -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                return next == StandalonePriceDigestStatus.SUSPENDED;
            }
            case SUSPENDED -> {
                return next == StandalonePriceDigestStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(StandalonePriceDigestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("standalone price digest %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
        this.version += 1;
    }

    public String label() {
        return String.format("%s %s", "standalone price digest", code);
    }

    public double adjustedLoad() {
        return Math.round((principal + (double) endsAt) * 100.0) / 100.0;
    }

    public StandalonePriceDigest copy() {
        return new StandalonePriceDigest(
                code,
                name,
                bookingDate,
                endsAt,
                version,
                discount,
                expiresAt,
                principal,
                createdAt,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
