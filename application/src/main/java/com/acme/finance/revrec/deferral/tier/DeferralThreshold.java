package com.acme.finance.revrec.deferral.tier;

import com.acme.finance.kit.text.Text;

/** A deferral threshold as the deferral team keeps it. */
public final class DeferralThreshold {
    private String code;
    private String title;
    private String entityCode;
    private final String counterparty;
    private final double exposure;
    private DeferralThresholdStatus status;

    public DeferralThreshold(
            String code,
            String title,
            String entityCode,
            String counterparty,
            double exposure,
            DeferralThresholdStatus status) {
        this.code = code;
        this.title = title;
        this.entityCode = entityCode;
        this.counterparty = counterparty;
        this.exposure = exposure;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public void setEntityCode(String entityCode) {
        this.entityCode = entityCode;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public double getExposure() {
        return exposure;
    }

    public DeferralThresholdStatus getStatus() {
        return status;
    }

    public void setStatus(DeferralThresholdStatus status) {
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

    public boolean canMoveTo(DeferralThresholdStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case REVOKED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                switch (next) {
                    case EXPIRED -> {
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

    public void moveTo(DeferralThresholdStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("deferral threshold %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public double measuredValue() {
        return exposure;
    }

    public DeferralThreshold copy() {
        return new DeferralThreshold(code, title, entityCode, counterparty, exposure, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
