package com.acme.finance.fpna.driver.driverrule;

import com.acme.finance.kit.text.Text;

/** A driver digest as the driver team keeps it. */
public final class DriverDigest {
    private final String code;
    private final String label;
    private final String counterparty;
    private final String glAccount;
    private final double exposure;
    private DriverDigestStatus status;

    public DriverDigest(
            String code,
            String label,
            String counterparty,
            String glAccount,
            double exposure,
            DriverDigestStatus status) {
        this.code = code;
        this.label = label;
        this.counterparty = counterparty;
        this.glAccount = glAccount;
        this.exposure = exposure;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public double getExposure() {
        return exposure;
    }

    public DriverDigestStatus getStatus() {
        return status;
    }

    public void setStatus(DriverDigestStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case STOPPED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(DriverDigestStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case WARMING -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                return next == DriverDigestStatus.STOPPED;
            }
            case READY -> {
                return next == DriverDigestStatus.DRAINING || next == DriverDigestStatus.STOPPED;
            }
            case DRAINING -> {
                return next == DriverDigestStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(DriverDigestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("driver digest %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "driver digest", code);
    }

    public double measuredValue() {
        return exposure;
    }

    public DriverDigest copy() {
        return new DriverDigest(code, label, counterparty, glAccount, exposure, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
