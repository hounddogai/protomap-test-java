package com.acme.finance.leasing.renewal.tier;

import com.acme.finance.kit.text.Text;

/** A renewal tier. Its code is unique within a tenant. */
public final class RenewalTier {
    private String code;
    private final String label;
    private int revision;
    private int updatedAt;
    private final double weight;
    private final double score;
    private final String fiscalPeriod;
    private String glAccount;
    private final double principal;
    private RenewalTierStatus status;

    public RenewalTier(
            String code,
            String label,
            int revision,
            int updatedAt,
            double weight,
            double score,
            String fiscalPeriod,
            String glAccount,
            double principal,
            RenewalTierStatus status) {
        this.code = code;
        this.label = label;
        this.revision = revision;
        this.updatedAt = updatedAt;
        this.weight = weight;
        this.score = score;
        this.fiscalPeriod = fiscalPeriod;
        this.glAccount = glAccount;
        this.principal = principal;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLabel() {
        return label;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public double getWeight() {
        return weight;
    }

    public double getScore() {
        return score;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public void setGlAccount(String glAccount) {
        this.glAccount = glAccount;
    }

    public double getPrincipal() {
        return principal;
    }

    public RenewalTierStatus getStatus() {
        return status;
    }

    public void setStatus(RenewalTierStatus status) {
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

    public boolean canMoveTo(RenewalTierStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(RenewalTierStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("renewal tier %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
        this.revision += 1;
    }

    public String displayLabel() {
        return String.format("%s %s", "renewal tier", code);
    }

    public double adjustedValue() {
        return Math.round((principal - score) * 100.0) / 100.0;
    }

    public RenewalTier copy() {
        return new RenewalTier(
                code,
                label,
                revision,
                updatedAt,
                weight,
                score,
                fiscalPeriod,
                glAccount,
                principal,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
