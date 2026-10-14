package com.acme.finance.revrec.deferral.overrideitem;

import com.acme.finance.kit.text.Text;

/** A manual deferral claim as the deferral team keeps it. */
public final class ManualDeferralClaim {
    private final String code;
    private final String name;
    private String glAccount;
    private int revision;
    private double fxRate;
    private String fiscalPeriod;
    private final int capacity;
    private double interestRate;
    private final String summary;
    private ManualDeferralClaimStatus status;

    public ManualDeferralClaim(
            String code,
            String name,
            String glAccount,
            int revision,
            double fxRate,
            String fiscalPeriod,
            int capacity,
            double interestRate,
            String summary,
            ManualDeferralClaimStatus status) {
        this.code = code;
        this.name = name;
        this.glAccount = glAccount;
        this.revision = revision;
        this.fxRate = fxRate;
        this.fiscalPeriod = fiscalPeriod;
        this.capacity = capacity;
        this.interestRate = interestRate;
        this.summary = summary;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public void setGlAccount(String glAccount) {
        this.glAccount = glAccount;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public double getFxRate() {
        return fxRate;
    }

    public void setFxRate(double fxRate) {
        this.fxRate = fxRate;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public void setFiscalPeriod(String fiscalPeriod) {
        this.fiscalPeriod = fiscalPeriod;
    }

    public int getCapacity() {
        return capacity;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(double interestRate) {
        this.interestRate = interestRate;
    }

    public String getSummary() {
        return summary;
    }

    public ManualDeferralClaimStatus getStatus() {
        return status;
    }

    public void setStatus(ManualDeferralClaimStatus status) {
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

    public boolean canMoveTo(ManualDeferralClaimStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == ManualDeferralClaimStatus.REJECTED || next == ManualDeferralClaimStatus.WITHDRAWN;
            }
            case APPROVED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case REJECTED -> {
                return next == ManualDeferralClaimStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(ManualDeferralClaimStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("manual deferral claim %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String label() {
        return String.format("%s %s", "manual deferral claim", code);
    }

    public double projectedLoad() {
        return Math.round(((double) capacity + (double) revision) * 100.0) / 100.0;
    }

    public ManualDeferralClaim copy() {
        return new ManualDeferralClaim(
                code,
                name,
                glAccount,
                revision,
                fxRate,
                fiscalPeriod,
                capacity,
                interestRate,
                summary,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
