package com.acme.finance.credit.exposure.manifest;

import com.acme.finance.kit.text.Text;

/** A exposure allocation. Its code is unique within a tenant. */
public final class ExposureAllocation {
    private final String code;
    private final String title;
    private String fiscalPeriod;
    private final double ratio;
    private String contactEmail;
    private ExposureAllocationStatus status;

    public ExposureAllocation(
            String code,
            String title,
            String fiscalPeriod,
            double ratio,
            String contactEmail,
            ExposureAllocationStatus status) {
        this.code = code;
        this.title = title;
        this.fiscalPeriod = fiscalPeriod;
        this.ratio = ratio;
        this.contactEmail = contactEmail;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public void setFiscalPeriod(String fiscalPeriod) {
        this.fiscalPeriod = fiscalPeriod;
    }

    public double getRatio() {
        return ratio;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public void setContactEmail(String contactEmail) {
        this.contactEmail = contactEmail;
    }

    public ExposureAllocationStatus getStatus() {
        return status;
    }

    public void setStatus(ExposureAllocationStatus status) {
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

    public boolean canMoveTo(ExposureAllocationStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case ACTIVE -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                switch (next) {
                    case SUSPENDED, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                switch (next) {
                    case SUSPENDED -> {
                        return true;
                    }
                }
                return false;
            }
            case SUSPENDED -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(ExposureAllocationStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("exposure allocation %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "exposure allocation", code);
    }

    public double measuredValue() {
        return ratio;
    }

    public ExposureAllocation copy() {
        return new ExposureAllocation(code, title, fiscalPeriod, ratio, contactEmail, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
