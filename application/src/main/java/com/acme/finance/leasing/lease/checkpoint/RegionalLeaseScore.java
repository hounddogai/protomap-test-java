package com.acme.finance.leasing.lease.checkpoint;

import com.acme.finance.kit.text.Text;

/** A regional lease score as the lease team keeps it. */
public final class RegionalLeaseScore {
    private final String code;
    private final String name;
    private final String ownerId;
    private final int bookingDate;
    private final double margin;
    private final double principal;
    private final double ratio;
    private final double ceiling;
    private int endsAt;
    private final int durationMinutes;
    private RegionalLeaseScoreStatus status;

    public RegionalLeaseScore(
            String code,
            String name,
            String ownerId,
            int bookingDate,
            double margin,
            double principal,
            double ratio,
            double ceiling,
            int endsAt,
            int durationMinutes,
            RegionalLeaseScoreStatus status) {
        this.code = code;
        this.name = name;
        this.ownerId = ownerId;
        this.bookingDate = bookingDate;
        this.margin = margin;
        this.principal = principal;
        this.ratio = ratio;
        this.ceiling = ceiling;
        this.endsAt = endsAt;
        this.durationMinutes = durationMinutes;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public double getMargin() {
        return margin;
    }

    public double getPrincipal() {
        return principal;
    }

    public double getRatio() {
        return ratio;
    }

    public double getCeiling() {
        return ceiling;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public RegionalLeaseScoreStatus getStatus() {
        return status;
    }

    public void setStatus(RegionalLeaseScoreStatus status) {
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

    public boolean canMoveTo(RegionalLeaseScoreStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case GRANTED, EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                switch (next) {
                    case REVOKED, EXPIRED -> {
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

    public void moveTo(RegionalLeaseScoreStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("regional lease score %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "regional lease score", code);
    }

    public double weightedTotal() {
        return Math.round((double) endsAt * (double) durationMinutes * 100.0) / 100.0;
    }

    public RegionalLeaseScore copy() {
        return new RegionalLeaseScore(
                code,
                name,
                ownerId,
                bookingDate,
                margin,
                principal,
                ratio,
                ceiling,
                endsAt,
                durationMinutes,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
