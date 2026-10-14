package com.acme.finance.investor.fund.budget;

import com.acme.finance.kit.text.Text;

/** One fund entry, with what the planners need to act on it. */
public final class FundEntry {
    private final String code;
    private final String name;
    private String glAccount;
    private double maximum;
    private int batchSize;
    private int expiresAt;
    private String fiscalPeriod;
    private final int retries;
    private final String ownerId;
    private final String phone;
    private FundEntryStatus status;

    public FundEntry(
            String code,
            String name,
            String glAccount,
            double maximum,
            int batchSize,
            int expiresAt,
            String fiscalPeriod,
            int retries,
            String ownerId,
            String phone,
            FundEntryStatus status) {
        this.code = code;
        this.name = name;
        this.glAccount = glAccount;
        this.maximum = maximum;
        this.batchSize = batchSize;
        this.expiresAt = expiresAt;
        this.fiscalPeriod = fiscalPeriod;
        this.retries = retries;
        this.ownerId = ownerId;
        this.phone = phone;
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

    public double getMaximum() {
        return maximum;
    }

    public void setMaximum(double maximum) {
        this.maximum = maximum;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public void setBatchSize(int batchSize) {
        this.batchSize = batchSize;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public void setFiscalPeriod(String fiscalPeriod) {
        this.fiscalPeriod = fiscalPeriod;
    }

    public int getRetries() {
        return retries;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public String getPhone() {
        return phone;
    }

    public FundEntryStatus getStatus() {
        return status;
    }

    public void setStatus(FundEntryStatus status) {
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

    public boolean canMoveTo(FundEntryStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case COMPLETED, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                return next == FundEntryStatus.IN_PROGRESS || next == FundEntryStatus.COMPLETED;
            }
            case IN_PROGRESS -> {
                return next == FundEntryStatus.COMPLETED;
            }
            case COMPLETED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(FundEntryStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("fund entry %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public double effectiveValue() {
        return Math.round(((double) batchSize + (double) expiresAt) * 100.0) / 100.0;
    }

    public FundEntry copy() {
        return new FundEntry(
                code,
                name,
                glAccount,
                maximum,
                batchSize,
                expiresAt,
                fiscalPeriod,
                retries,
                ownerId,
                phone,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
