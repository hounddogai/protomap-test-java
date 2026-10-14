package com.acme.finance.revrec.deferral.mapping;

import com.acme.finance.kit.text.Text;

/** The record of a adaptive deferral mapping and its current status. */
public final class AdaptiveDeferralMapping {
    private final String code;
    private String name;
    private String ledgerCode;
    private final String country;
    private final boolean visible;
    private double principal;
    private final double floorValue;
    private AdaptiveDeferralMappingStatus status;

    public AdaptiveDeferralMapping(
            String code,
            String name,
            String ledgerCode,
            String country,
            boolean visible,
            double principal,
            double floorValue,
            AdaptiveDeferralMappingStatus status) {
        this.code = code;
        this.name = name;
        this.ledgerCode = ledgerCode;
        this.country = country;
        this.visible = visible;
        this.principal = principal;
        this.floorValue = floorValue;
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

    public String getLedgerCode() {
        return ledgerCode;
    }

    public void setLedgerCode(String ledgerCode) {
        this.ledgerCode = ledgerCode;
    }

    public String getCountry() {
        return country;
    }

    public boolean isVisible() {
        return visible;
    }

    public double getPrincipal() {
        return principal;
    }

    public void setPrincipal(double principal) {
        this.principal = principal;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public AdaptiveDeferralMappingStatus getStatus() {
        return status;
    }

    public void setStatus(AdaptiveDeferralMappingStatus status) {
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

    public boolean canMoveTo(AdaptiveDeferralMappingStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == AdaptiveDeferralMappingStatus.GRANTED;
            }
            case GRANTED -> {
                return next == AdaptiveDeferralMappingStatus.REVOKED || next == AdaptiveDeferralMappingStatus.EXPIRED;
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

    public void moveTo(AdaptiveDeferralMappingStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("adaptive deferral mapping %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public double adjustedValue() {
        return Math.round(floorValue * principal * 100.0) / 100.0;
    }

    public AdaptiveDeferralMapping copy() {
        return new AdaptiveDeferralMapping(code, name, ledgerCode, country, visible, principal, floorValue, status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
