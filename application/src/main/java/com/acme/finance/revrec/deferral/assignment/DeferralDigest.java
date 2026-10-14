package com.acme.finance.revrec.deferral.assignment;

import com.acme.finance.kit.text.Text;

/** One deferral digest, with what the planners need to act on it. */
public final class DeferralDigest {
    private final String code;
    private final String name;
    private int updatedAt;
    private int quantity;
    private final int createdAt;
    private final double principal;
    private final String country;
    private final String checksum;
    private final String glAccount;
    private final String externalRef;
    private DeferralDigestStatus status;

    public DeferralDigest(
            String code,
            String name,
            int updatedAt,
            int quantity,
            int createdAt,
            double principal,
            String country,
            String checksum,
            String glAccount,
            String externalRef,
            DeferralDigestStatus status) {
        this.code = code;
        this.name = name;
        this.updatedAt = updatedAt;
        this.quantity = quantity;
        this.createdAt = createdAt;
        this.principal = principal;
        this.country = country;
        this.checksum = checksum;
        this.glAccount = glAccount;
        this.externalRef = externalRef;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public double getPrincipal() {
        return principal;
    }

    public String getCountry() {
        return country;
    }

    public String getChecksum() {
        return checksum;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public DeferralDigestStatus getStatus() {
        return status;
    }

    public void setStatus(DeferralDigestStatus status) {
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

    public boolean canMoveTo(DeferralDigestStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == DeferralDigestStatus.REVOKED || next == DeferralDigestStatus.EXPIRED;
            }
            case GRANTED -> {
                return next == DeferralDigestStatus.REVOKED || next == DeferralDigestStatus.EXPIRED;
            }
            case REVOKED -> {
                return next == DeferralDigestStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(DeferralDigestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("deferral digest %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public double projectedValue() {
        return Math.round(principal * (double) updatedAt * 100.0) / 100.0;
    }

    public DeferralDigest copy() {
        return new DeferralDigest(
                code,
                name,
                updatedAt,
                quantity,
                createdAt,
                principal,
                country,
                checksum,
                glAccount,
                externalRef,
                status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
