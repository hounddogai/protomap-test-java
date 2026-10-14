package com.acme.finance.regreport.attestation.tier;

import com.acme.finance.kit.text.Text;

/** The record of a attestation tier and its current status. */
public final class AttestationTier {
    private String code;
    private String title;
    private int startsAt;
    private final double exposure;
    private double cost;
    private AttestationTierStatus status;

    public AttestationTier(
            String code,
            String title,
            int startsAt,
            double exposure,
            double cost,
            AttestationTierStatus status) {
        this.code = code;
        this.title = title;
        this.startsAt = startsAt;
        this.exposure = exposure;
        this.cost = cost;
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

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public double getExposure() {
        return exposure;
    }

    public double getCost() {
        return cost;
    }

    public void setCost(double cost) {
        this.cost = cost;
    }

    public AttestationTierStatus getStatus() {
        return status;
    }

    public void setStatus(AttestationTierStatus status) {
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

    public boolean canMoveTo(AttestationTierStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == AttestationTierStatus.APPROVED;
            }
            case APPROVED -> {
                switch (next) {
                    case REJECTED, WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case REJECTED -> {
                return next == AttestationTierStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(AttestationTierStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("attestation tier %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "attestation tier", code);
    }

    public double projectedLoad() {
        return Math.round((double) startsAt * exposure * 100.0) / 100.0;
    }

    public AttestationTier copy() {
        return new AttestationTier(code, title, startsAt, exposure, cost, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
