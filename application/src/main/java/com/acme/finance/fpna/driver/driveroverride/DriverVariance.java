package com.acme.finance.fpna.driver.driveroverride;

import com.acme.finance.kit.text.Text;

/** A driver variance as the driver team keeps it. */
public final class DriverVariance {
    private final String code;
    private final String title;
    private final String timezone;
    private final String ledgerCode;
    private final int tenorDays;
    private final String label;
    private final boolean archived;
    private DriverVarianceStatus status;

    public DriverVariance(
            String code,
            String title,
            String timezone,
            String ledgerCode,
            int tenorDays,
            String label,
            boolean archived,
            DriverVarianceStatus status) {
        this.code = code;
        this.title = title;
        this.timezone = timezone;
        this.ledgerCode = ledgerCode;
        this.tenorDays = tenorDays;
        this.label = label;
        this.archived = archived;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getTimezone() {
        return timezone;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public String getLabel() {
        return label;
    }

    public boolean isArchived() {
        return archived;
    }

    public DriverVarianceStatus getStatus() {
        return status;
    }

    public void setStatus(DriverVarianceStatus status) {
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

    public boolean canMoveTo(DriverVarianceStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == DriverVarianceStatus.GRANTED;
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

    public void moveTo(DriverVarianceStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("driver variance %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "driver variance", code);
    }

    public double measuredValue() {
        return (double) tenorDays;
    }

    public DriverVariance copy() {
        return new DriverVariance(code, title, timezone, ledgerCode, tenorDays, label, archived, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
