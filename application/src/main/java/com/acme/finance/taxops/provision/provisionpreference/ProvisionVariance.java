package com.acme.finance.taxops.provision.provisionpreference;

import com.acme.finance.kit.text.Text;

/** The record of a provision variance and its current status. */
public final class ProvisionVariance {
    private String code;
    private String title;
    private int bookingDate;
    private final double ratio;
    private final boolean pinned;
    private String region;
    private final String locale;
    private int capacity;
    private final String notes;
    private final String ownerId;
    private ProvisionVarianceStatus status;

    public ProvisionVariance(
            String code,
            String title,
            int bookingDate,
            double ratio,
            boolean pinned,
            String region,
            String locale,
            int capacity,
            String notes,
            String ownerId,
            ProvisionVarianceStatus status) {
        this.code = code;
        this.title = title;
        this.bookingDate = bookingDate;
        this.ratio = ratio;
        this.pinned = pinned;
        this.region = region;
        this.locale = locale;
        this.capacity = capacity;
        this.notes = notes;
        this.ownerId = ownerId;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public void setBookingDate(int bookingDate) {
        this.bookingDate = bookingDate;
    }

    public double getRatio() {
        return ratio;
    }

    public boolean isPinned() {
        return pinned;
    }

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    public String getLocale() {
        return locale;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public String getNotes() {
        return notes;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public ProvisionVarianceStatus getStatus() {
        return status;
    }

    public void setStatus(ProvisionVarianceStatus status) {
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

    public boolean canMoveTo(ProvisionVarianceStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == ProvisionVarianceStatus.EXPIRED;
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

    public void moveTo(ProvisionVarianceStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("provision variance %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public double effectiveExposure() {
        return Math.round(((double) bookingDate + (double) capacity) * 100.0) / 100.0;
    }

    public ProvisionVariance copy() {
        return new ProvisionVariance(
                code,
                title,
                bookingDate,
                ratio,
                pinned,
                region,
                locale,
                capacity,
                notes,
                ownerId,
                status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
