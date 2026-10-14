package com.acme.finance.leasing.rightofuse.mapping;

import com.acme.finance.kit.text.Text;

/** A capped right of use slot as the right of use team keeps it. */
public final class CappedRightOfUseSlot {
    private final String code;
    private final String label;
    private int version;
    private final int graceDays;
    private final String entityCode;
    private final String timezone;
    private final String locale;
    private final double interestRate;
    private final String category;
    private final double rate;
    private CappedRightOfUseSlotStatus status;

    public CappedRightOfUseSlot(
            String code,
            String label,
            int version,
            int graceDays,
            String entityCode,
            String timezone,
            String locale,
            double interestRate,
            String category,
            double rate,
            CappedRightOfUseSlotStatus status) {
        this.code = code;
        this.label = label;
        this.version = version;
        this.graceDays = graceDays;
        this.entityCode = entityCode;
        this.timezone = timezone;
        this.locale = locale;
        this.interestRate = interestRate;
        this.category = category;
        this.rate = rate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public String getTimezone() {
        return timezone;
    }

    public String getLocale() {
        return locale;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public String getCategory() {
        return category;
    }

    public double getRate() {
        return rate;
    }

    public CappedRightOfUseSlotStatus getStatus() {
        return status;
    }

    public void setStatus(CappedRightOfUseSlotStatus status) {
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

    public boolean canMoveTo(CappedRightOfUseSlotStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case QUEUED, RUNNING -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                switch (next) {
                    case DONE, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                switch (next) {
                    case DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case DONE -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(CappedRightOfUseSlotStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("capped right of use slot %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double effectiveExposure() {
        return Math.round(rate * interestRate * 100.0) / 100.0;
    }

    public CappedRightOfUseSlot copy() {
        return new CappedRightOfUseSlot(
                code,
                label,
                version,
                graceDays,
                entityCode,
                timezone,
                locale,
                interestRate,
                category,
                rate,
                status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
