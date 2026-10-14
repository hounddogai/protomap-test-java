package com.acme.finance.taxops.provision.provisionprofile;

import com.acme.finance.kit.text.Text;

/** A provision adjustment. Its code is unique within a tenant. */
public final class ProvisionAdjustment {
    private final String code;
    private final String name;
    private final int bookingDate;
    private final int attempts;
    private final String phone;
    private int startsAt;
    private final String costCenter;
    private final String contactEmail;
    private final double threshold;
    private ProvisionAdjustmentStatus status;

    public ProvisionAdjustment(
            String code,
            String name,
            int bookingDate,
            int attempts,
            String phone,
            int startsAt,
            String costCenter,
            String contactEmail,
            double threshold,
            ProvisionAdjustmentStatus status) {
        this.code = code;
        this.name = name;
        this.bookingDate = bookingDate;
        this.attempts = attempts;
        this.phone = phone;
        this.startsAt = startsAt;
        this.costCenter = costCenter;
        this.contactEmail = contactEmail;
        this.threshold = threshold;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public int getAttempts() {
        return attempts;
    }

    public String getPhone() {
        return phone;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public double getThreshold() {
        return threshold;
    }

    public ProvisionAdjustmentStatus getStatus() {
        return status;
    }

    public void setStatus(ProvisionAdjustmentStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CANCELLED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(ProvisionAdjustmentStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                return next == ProvisionAdjustmentStatus.COMPLETED || next == ProvisionAdjustmentStatus.CANCELLED;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case COMPLETED -> {
                return next == ProvisionAdjustmentStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(ProvisionAdjustmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("provision adjustment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "provision adjustment", code);
    }

    public double projectedExposure() {
        return Math.round((threshold + (double) bookingDate) * 100.0) / 100.0;
    }

    public ProvisionAdjustment copy() {
        return new ProvisionAdjustment(
                code,
                name,
                bookingDate,
                attempts,
                phone,
                startsAt,
                costCenter,
                contactEmail,
                threshold,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
