package com.acme.finance.taxops.taxreturn.draft;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** A tax return exception as the tax return team keeps it. */
public final class TaxReturnException {
    private final String code;
    private final String title;
    private final String costCenter;
    private final String contactEmail;
    private final Map<String, String> attributes;
    private final String locale;
    private final boolean visible;
    private final boolean approved;
    private final double interestRate;
    private final String fiscalPeriod;
    private TaxReturnExceptionStatus status;

    public TaxReturnException(
            String code,
            String title,
            String costCenter,
            String contactEmail,
            Map<String, String> attributes,
            String locale,
            boolean visible,
            boolean approved,
            double interestRate,
            String fiscalPeriod,
            TaxReturnExceptionStatus status) {
        this.code = code;
        this.title = title;
        this.costCenter = costCenter;
        this.contactEmail = contactEmail;
        this.attributes = attributes;
        this.locale = locale;
        this.visible = visible;
        this.approved = approved;
        this.interestRate = interestRate;
        this.fiscalPeriod = fiscalPeriod;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public String getLocale() {
        return locale;
    }

    public boolean isVisible() {
        return visible;
    }

    public boolean isApproved() {
        return approved;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public TaxReturnExceptionStatus getStatus() {
        return status;
    }

    public void setStatus(TaxReturnExceptionStatus status) {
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

    public boolean canMoveTo(TaxReturnExceptionStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case WARMING, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                return next == TaxReturnExceptionStatus.STOPPED;
            }
            case READY -> {
                return next == TaxReturnExceptionStatus.DRAINING;
            }
            case DRAINING -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(TaxReturnExceptionStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("tax return exception %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public String attribute(String key, String fallback) {
        String found = attributes.get(key);
        if (found == null) {
            return fallback;
        }
        if ("".equals(found.strip())) {
            return fallback;
        }
        return found;
    }

    public double measuredValue() {
        return interestRate;
    }

    public TaxReturnException copy() {
        return new TaxReturnException(
                code,
                title,
                costCenter,
                contactEmail,
                attributes,
                locale,
                visible,
                approved,
                interestRate,
                fiscalPeriod,
                status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
