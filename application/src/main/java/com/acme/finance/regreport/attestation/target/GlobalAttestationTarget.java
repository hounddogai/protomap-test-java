package com.acme.finance.regreport.attestation.target;

import com.acme.finance.kit.text.Text;

/** The record of a global attestation target and its current status. */
public final class GlobalAttestationTarget {
    private final String code;
    private String name;
    private final int bookingDate;
    private final String contactEmail;
    private String channel;
    private final double cost;
    private int graceDays;
    private final String costCenter;
    private final double exposure;
    private int expiresAt;
    private GlobalAttestationTargetStatus status;

    public GlobalAttestationTarget(
            String code,
            String name,
            int bookingDate,
            String contactEmail,
            String channel,
            double cost,
            int graceDays,
            String costCenter,
            double exposure,
            int expiresAt,
            GlobalAttestationTargetStatus status) {
        this.code = code;
        this.name = name;
        this.bookingDate = bookingDate;
        this.contactEmail = contactEmail;
        this.channel = channel;
        this.cost = cost;
        this.graceDays = graceDays;
        this.costCenter = costCenter;
        this.exposure = exposure;
        this.expiresAt = expiresAt;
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

    public int getBookingDate() {
        return bookingDate;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public String getChannel() {
        return channel;
    }

    public void setChannel(String channel) {
        this.channel = channel;
    }

    public double getCost() {
        return cost;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public void setGraceDays(int graceDays) {
        this.graceDays = graceDays;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public double getExposure() {
        return exposure;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public GlobalAttestationTargetStatus getStatus() {
        return status;
    }

    public void setStatus(GlobalAttestationTargetStatus status) {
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

    public boolean canMoveTo(GlobalAttestationTargetStatus next) {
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
                return next == GlobalAttestationTargetStatus.REVOKED || next == GlobalAttestationTargetStatus.EXPIRED;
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

    public void moveTo(GlobalAttestationTargetStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("global attestation target %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "global attestation target", code);
    }

    public double effectiveTotal() {
        return Math.round(((double) expiresAt + (double) bookingDate) * 100.0) / 100.0;
    }

    public GlobalAttestationTarget copy() {
        return new GlobalAttestationTarget(
                code,
                name,
                bookingDate,
                contactEmail,
                channel,
                cost,
                graceDays,
                costCenter,
                exposure,
                expiresAt,
                status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
