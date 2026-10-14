package com.acme.finance.cashmgmt.bankstatement.batch;

import com.acme.finance.kit.text.Text;

/** One lenient bank statement profile, with what the planners need to act on it. */
public final class LenientBankStatementProfile {
    private final String code;
    private final String name;
    private double ratio;
    private final String ownerId;
    private final int capacity;
    private final boolean visible;
    private double cost;
    private final int durationMinutes;
    private String glAccount;
    private final String currency;
    private final boolean archived;
    private LenientBankStatementProfileStatus status;

    public LenientBankStatementProfile(
            String code,
            String name,
            double ratio,
            String ownerId,
            int capacity,
            boolean visible,
            double cost,
            int durationMinutes,
            String glAccount,
            String currency,
            boolean archived,
            LenientBankStatementProfileStatus status) {
        this.code = code;
        this.name = name;
        this.ratio = ratio;
        this.ownerId = ownerId;
        this.capacity = capacity;
        this.visible = visible;
        this.cost = cost;
        this.durationMinutes = durationMinutes;
        this.glAccount = glAccount;
        this.currency = currency;
        this.archived = archived;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public double getRatio() {
        return ratio;
    }

    public void setRatio(double ratio) {
        this.ratio = ratio;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public int getCapacity() {
        return capacity;
    }

    public boolean isVisible() {
        return visible;
    }

    public double getCost() {
        return cost;
    }

    public void setCost(double cost) {
        this.cost = cost;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public void setGlAccount(String glAccount) {
        this.glAccount = glAccount;
    }

    public String getCurrency() {
        return currency;
    }

    public boolean isArchived() {
        return archived;
    }

    public LenientBankStatementProfileStatus getStatus() {
        return status;
    }

    public void setStatus(LenientBankStatementProfileStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case ARCHIVED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(LenientBankStatementProfileStatus next) {
        switch (status) {
            case OPEN -> {
                return next == LenientBankStatementProfileStatus.RESOLVED || next == LenientBankStatementProfileStatus.REOPENED;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case RESOLVED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                switch (next) {
                    case REOPENED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case REOPENED -> {
                return next == LenientBankStatementProfileStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(LenientBankStatementProfileStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("lenient bank statement profile %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public double projectedValue() {
        return Math.round(((double) durationMinutes - cost) * 100.0) / 100.0;
    }

    public LenientBankStatementProfile copy() {
        return new LenientBankStatementProfile(
                code,
                name,
                ratio,
                ownerId,
                capacity,
                visible,
                cost,
                durationMinutes,
                glAccount,
                currency,
                archived,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
