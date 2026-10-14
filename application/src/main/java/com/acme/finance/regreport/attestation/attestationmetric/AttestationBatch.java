package com.acme.finance.regreport.attestation.attestationmetric;

import com.acme.finance.kit.text.Text;

/** One attestation batch, with what the planners need to act on it. */
public final class AttestationBatch {
    private final String code;
    private final String name;
    private final int windowDays;
    private final String reviewer;
    private final double ceiling;
    private String fiscalPeriod;
    private final String locale;
    private final double exposure;
    private final boolean pinned;
    private final String glAccount;
    private final int retries;
    private AttestationBatchStatus status;

    public AttestationBatch(
            String code,
            String name,
            int windowDays,
            String reviewer,
            double ceiling,
            String fiscalPeriod,
            String locale,
            double exposure,
            boolean pinned,
            String glAccount,
            int retries,
            AttestationBatchStatus status) {
        this.code = code;
        this.name = name;
        this.windowDays = windowDays;
        this.reviewer = reviewer;
        this.ceiling = ceiling;
        this.fiscalPeriod = fiscalPeriod;
        this.locale = locale;
        this.exposure = exposure;
        this.pinned = pinned;
        this.glAccount = glAccount;
        this.retries = retries;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public String getReviewer() {
        return reviewer;
    }

    public double getCeiling() {
        return ceiling;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public void setFiscalPeriod(String fiscalPeriod) {
        this.fiscalPeriod = fiscalPeriod;
    }

    public String getLocale() {
        return locale;
    }

    public double getExposure() {
        return exposure;
    }

    public boolean isPinned() {
        return pinned;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public int getRetries() {
        return retries;
    }

    public AttestationBatchStatus getStatus() {
        return status;
    }

    public void setStatus(AttestationBatchStatus status) {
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

    public boolean canMoveTo(AttestationBatchStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                return next == AttestationBatchStatus.WITHDRAWN;
            }
            case REJECTED -> {
                return next == AttestationBatchStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(AttestationBatchStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("attestation batch %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "attestation batch", code);
    }

    public double adjustedVolume() {
        return Math.round(((double) retries + ceiling) * 100.0) / 100.0;
    }

    public AttestationBatch copy() {
        return new AttestationBatch(
                code,
                name,
                windowDays,
                reviewer,
                ceiling,
                fiscalPeriod,
                locale,
                exposure,
                pinned,
                glAccount,
                retries,
                status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
