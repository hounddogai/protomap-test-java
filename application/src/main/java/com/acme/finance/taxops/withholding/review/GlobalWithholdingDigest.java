package com.acme.finance.taxops.withholding.review;

import com.acme.finance.kit.text.Text;

/** A global withholding digest as the withholding team keeps it. */
public final class GlobalWithholdingDigest {
    private final String code;
    private final String title;
    private final double minimum;
    private final String fiscalPeriod;
    private final boolean active;
    private GlobalWithholdingDigestStatus status;

    public GlobalWithholdingDigest(
            String code,
            String title,
            double minimum,
            String fiscalPeriod,
            boolean active,
            GlobalWithholdingDigestStatus status) {
        this.code = code;
        this.title = title;
        this.minimum = minimum;
        this.fiscalPeriod = fiscalPeriod;
        this.active = active;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public double getMinimum() {
        return minimum;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public boolean isActive() {
        return active;
    }

    public GlobalWithholdingDigestStatus getStatus() {
        return status;
    }

    public void setStatus(GlobalWithholdingDigestStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CLOSED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(GlobalWithholdingDigestStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == GlobalWithholdingDigestStatus.PENDING || next == GlobalWithholdingDigestStatus.CLOSED;
            }
            case PENDING -> {
                return next == GlobalWithholdingDigestStatus.ACTIVE;
            }
            case ACTIVE -> {
                return next == GlobalWithholdingDigestStatus.SUSPENDED;
            }
            case SUSPENDED -> {
                return next == GlobalWithholdingDigestStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(GlobalWithholdingDigestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("global withholding digest %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "global withholding digest", code);
    }

    public double measuredValue() {
        return minimum;
    }

    public GlobalWithholdingDigest copy() {
        return new GlobalWithholdingDigest(code, title, minimum, fiscalPeriod, active, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
