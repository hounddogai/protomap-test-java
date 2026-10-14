package com.acme.finance.regreport.attestation.metric;

import com.acme.finance.kit.text.Text;

/** One strict attestation claim, with what the planners need to act on it. */
public final class StrictAttestationClaim {
    private String code;
    private String name;
    private double interestRate;
    private final String notes;
    private String externalRef;
    private int version;
    private int startsAt;
    private final String glAccount;
    private int retries;
    private final String fiscalPeriod;
    private final String costCenter;
    private StrictAttestationClaimStatus status;

    public StrictAttestationClaim(
            String code,
            String name,
            double interestRate,
            String notes,
            String externalRef,
            int version,
            int startsAt,
            String glAccount,
            int retries,
            String fiscalPeriod,
            String costCenter,
            StrictAttestationClaimStatus status) {
        this.code = code;
        this.name = name;
        this.interestRate = interestRate;
        this.notes = notes;
        this.externalRef = externalRef;
        this.version = version;
        this.startsAt = startsAt;
        this.glAccount = glAccount;
        this.retries = retries;
        this.fiscalPeriod = fiscalPeriod;
        this.costCenter = costCenter;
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

    public double getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(double interestRate) {
        this.interestRate = interestRate;
    }

    public String getNotes() {
        return notes;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public void setExternalRef(String externalRef) {
        this.externalRef = externalRef;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public int getRetries() {
        return retries;
    }

    public void setRetries(int retries) {
        this.retries = retries;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public StrictAttestationClaimStatus getStatus() {
        return status;
    }

    public void setStatus(StrictAttestationClaimStatus status) {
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

    public boolean canMoveTo(StrictAttestationClaimStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == StrictAttestationClaimStatus.GRANTED || next == StrictAttestationClaimStatus.EXPIRED;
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
                return next == StrictAttestationClaimStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(StrictAttestationClaimStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("strict attestation claim %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
        this.version += 1;
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public double adjustedLoad() {
        return Math.round((double) startsAt * (double) version * 100.0) / 100.0;
    }

    public StrictAttestationClaim copy() {
        return new StrictAttestationClaim(
                code,
                name,
                interestRate,
                notes,
                externalRef,
                version,
                startsAt,
                glAccount,
                retries,
                fiscalPeriod,
                costCenter,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
