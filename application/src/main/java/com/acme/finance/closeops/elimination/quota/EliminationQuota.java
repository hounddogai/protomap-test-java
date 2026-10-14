package com.acme.finance.closeops.elimination.quota;

import com.acme.finance.kit.text.Text;

/** One elimination quota, with what the planners need to act on it. */
public final class EliminationQuota {
    private String code;
    private String name;
    private String fiscalPeriod;
    private final boolean pinned;
    private String ledgerCode;
    private double threshold;
    private final double exposure;
    private final boolean visible;
    private int expiresAt;
    private EliminationQuotaStatus status;

    public EliminationQuota(
            String code,
            String name,
            String fiscalPeriod,
            boolean pinned,
            String ledgerCode,
            double threshold,
            double exposure,
            boolean visible,
            int expiresAt,
            EliminationQuotaStatus status) {
        this.code = code;
        this.name = name;
        this.fiscalPeriod = fiscalPeriod;
        this.pinned = pinned;
        this.ledgerCode = ledgerCode;
        this.threshold = threshold;
        this.exposure = exposure;
        this.visible = visible;
        this.expiresAt = expiresAt;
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

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public void setFiscalPeriod(String fiscalPeriod) {
        this.fiscalPeriod = fiscalPeriod;
    }

    public boolean isPinned() {
        return pinned;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public void setLedgerCode(String ledgerCode) {
        this.ledgerCode = ledgerCode;
    }

    public double getThreshold() {
        return threshold;
    }

    public void setThreshold(double threshold) {
        this.threshold = threshold;
    }

    public double getExposure() {
        return exposure;
    }

    public boolean isVisible() {
        return visible;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public EliminationQuotaStatus getStatus() {
        return status;
    }

    public void setStatus(EliminationQuotaStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case FAILED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(EliminationQuotaStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case DONE, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                return next == EliminationQuotaStatus.DONE;
            }
            case DONE -> {
                return next == EliminationQuotaStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(EliminationQuotaStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("elimination quota %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public double adjustedTotal() {
        return Math.round(((double) expiresAt + exposure) * 100.0) / 100.0;
    }

    public EliminationQuota copy() {
        return new EliminationQuota(
                code,
                name,
                fiscalPeriod,
                pinned,
                ledgerCode,
                threshold,
                exposure,
                visible,
                expiresAt,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
