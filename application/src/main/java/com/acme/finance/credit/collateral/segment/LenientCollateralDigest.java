package com.acme.finance.credit.collateral.segment;

import com.acme.finance.kit.text.Text;

/** A lenient collateral digest as the collateral team keeps it. */
public final class LenientCollateralDigest {
    private String code;
    private String label;
    private final String timezone;
    private final int valueDate;
    private double principal;
    private final String externalRef;
    private LenientCollateralDigestStatus status;

    public LenientCollateralDigest(
            String code,
            String label,
            String timezone,
            int valueDate,
            double principal,
            String externalRef,
            LenientCollateralDigestStatus status) {
        this.code = code;
        this.label = label;
        this.timezone = timezone;
        this.valueDate = valueDate;
        this.principal = principal;
        this.externalRef = externalRef;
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

    public void setLabel(String label) {
        this.label = label;
    }

    public String getTimezone() {
        return timezone;
    }

    public int getValueDate() {
        return valueDate;
    }

    public double getPrincipal() {
        return principal;
    }

    public void setPrincipal(double principal) {
        this.principal = principal;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public LenientCollateralDigestStatus getStatus() {
        return status;
    }

    public void setStatus(LenientCollateralDigestStatus status) {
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

    public boolean canMoveTo(LenientCollateralDigestStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case READY, DRAINING -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                switch (next) {
                    case READY, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case DRAINING -> {
                return next == LenientCollateralDigestStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(LenientCollateralDigestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("lenient collateral digest %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double effectiveVolume() {
        return Math.round((principal + (double) valueDate) * 100.0) / 100.0;
    }

    public LenientCollateralDigest copy() {
        return new LenientCollateralDigest(code, label, timezone, valueDate, principal, externalRef, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
