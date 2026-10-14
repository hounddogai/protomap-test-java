package com.acme.finance.fpna.planversion.baseline;

import com.acme.finance.kit.text.Text;

/** One batched plan version notice, with what the planners need to act on it. */
public final class BatchedPlanVersionNotice {
    private String code;
    private final String name;
    private int windowDays;
    private final String unit;
    private final double interestRate;
    private final double fxRate;
    private final String contactEmail;
    private final int tenorDays;
    private final String glAccount;
    private int expiresAt;
    private BatchedPlanVersionNoticeStatus status;

    public BatchedPlanVersionNotice(
            String code,
            String name,
            int windowDays,
            String unit,
            double interestRate,
            double fxRate,
            String contactEmail,
            int tenorDays,
            String glAccount,
            int expiresAt,
            BatchedPlanVersionNoticeStatus status) {
        this.code = code;
        this.name = name;
        this.windowDays = windowDays;
        this.unit = unit;
        this.interestRate = interestRate;
        this.fxRate = fxRate;
        this.contactEmail = contactEmail;
        this.tenorDays = tenorDays;
        this.glAccount = glAccount;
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

    public int getWindowDays() {
        return windowDays;
    }

    public void setWindowDays(int windowDays) {
        this.windowDays = windowDays;
    }

    public String getUnit() {
        return unit;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public double getFxRate() {
        return fxRate;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public BatchedPlanVersionNoticeStatus getStatus() {
        return status;
    }

    public void setStatus(BatchedPlanVersionNoticeStatus status) {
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

    public boolean canMoveTo(BatchedPlanVersionNoticeStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == BatchedPlanVersionNoticeStatus.APPROVED || next == BatchedPlanVersionNoticeStatus.WITHDRAWN;
            }
            case APPROVED -> {
                switch (next) {
                    case REJECTED -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(BatchedPlanVersionNoticeStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("batched plan version notice %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public double adjustedExposure() {
        return Math.round((double) tenorDays * (double) windowDays * 100.0) / 100.0;
    }

    public BatchedPlanVersionNotice copy() {
        return new BatchedPlanVersionNotice(
                code,
                name,
                windowDays,
                unit,
                interestRate,
                fxRate,
                contactEmail,
                tenorDays,
                glAccount,
                expiresAt,
                status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
