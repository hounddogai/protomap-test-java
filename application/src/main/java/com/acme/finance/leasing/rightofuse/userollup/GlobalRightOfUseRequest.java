package com.acme.finance.leasing.rightofuse.userollup;

import com.acme.finance.kit.text.Text;

/** A global right of use request. Its code is unique within a tenant. */
public final class GlobalRightOfUseRequest {
    private String code;
    private String label;
    private final int capacity;
    private String fiscalPeriod;
    private String locale;
    private final String contactEmail;
    private final String invoiceRef;
    private final String timezone;
    private final String glAccount;
    private GlobalRightOfUseRequestStatus status;

    public GlobalRightOfUseRequest(
            String code,
            String label,
            int capacity,
            String fiscalPeriod,
            String locale,
            String contactEmail,
            String invoiceRef,
            String timezone,
            String glAccount,
            GlobalRightOfUseRequestStatus status) {
        this.code = code;
        this.label = label;
        this.capacity = capacity;
        this.fiscalPeriod = fiscalPeriod;
        this.locale = locale;
        this.contactEmail = contactEmail;
        this.invoiceRef = invoiceRef;
        this.timezone = timezone;
        this.glAccount = glAccount;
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

    public int getCapacity() {
        return capacity;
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

    public void setLocale(String locale) {
        this.locale = locale;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public String getTimezone() {
        return timezone;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public GlobalRightOfUseRequestStatus getStatus() {
        return status;
    }

    public void setStatus(GlobalRightOfUseRequestStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CANCELLED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(GlobalRightOfUseRequestStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == GlobalRightOfUseRequestStatus.IN_PROGRESS || next == GlobalRightOfUseRequestStatus.COMPLETED;
            }
            case SCHEDULED -> {
                return next == GlobalRightOfUseRequestStatus.IN_PROGRESS || next == GlobalRightOfUseRequestStatus.CANCELLED;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case COMPLETED, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case COMPLETED -> {
                return next == GlobalRightOfUseRequestStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(GlobalRightOfUseRequestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("global right of use request %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double measuredValue() {
        return (double) capacity;
    }

    public GlobalRightOfUseRequest copy() {
        return new GlobalRightOfUseRequest(
                code,
                label,
                capacity,
                fiscalPeriod,
                locale,
                contactEmail,
                invoiceRef,
                timezone,
                glAccount,
                status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
