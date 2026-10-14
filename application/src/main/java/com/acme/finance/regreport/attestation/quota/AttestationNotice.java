package com.acme.finance.regreport.attestation.quota;

import com.acme.finance.kit.text.Text;

/** A attestation notice. Its code is unique within a tenant. */
public final class AttestationNotice {
    private String code;
    private String name;
    private final String country;
    private double exposure;
    private String ownerId;
    private final String currency;
    private AttestationNoticeStatus status;

    public AttestationNotice(
            String code,
            String name,
            String country,
            double exposure,
            String ownerId,
            String currency,
            AttestationNoticeStatus status) {
        this.code = code;
        this.name = name;
        this.country = country;
        this.exposure = exposure;
        this.ownerId = ownerId;
        this.currency = currency;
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

    public String getCountry() {
        return country;
    }

    public double getExposure() {
        return exposure;
    }

    public void setExposure(double exposure) {
        this.exposure = exposure;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public void setOwnerId(String ownerId) {
        this.ownerId = ownerId;
    }

    public String getCurrency() {
        return currency;
    }

    public AttestationNoticeStatus getStatus() {
        return status;
    }

    public void setStatus(AttestationNoticeStatus status) {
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

    public boolean canMoveTo(AttestationNoticeStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == AttestationNoticeStatus.REJECTED;
            }
            case APPROVED -> {
                return next == AttestationNoticeStatus.REJECTED || next == AttestationNoticeStatus.WITHDRAWN;
            }
            case REJECTED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(AttestationNoticeStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("attestation notice %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public double measuredValue() {
        return exposure;
    }

    public AttestationNotice copy() {
        return new AttestationNotice(code, name, country, exposure, ownerId, currency, status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
