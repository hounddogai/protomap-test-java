package com.acme.finance.leasing.remeasurement.agreement;

import com.acme.finance.kit.text.Text;

/** A remeasurement agreement. Its code is unique within a tenant. */
public final class RemeasurementAgreement {
    private String code;
    private final String title;
    private String fiscalPeriod;
    private double rate;
    private int version;
    private String checksum;
    private final int tenorDays;
    private RemeasurementAgreementStatus status;

    public RemeasurementAgreement(
            String code,
            String title,
            String fiscalPeriod,
            double rate,
            int version,
            String checksum,
            int tenorDays,
            RemeasurementAgreementStatus status) {
        this.code = code;
        this.title = title;
        this.fiscalPeriod = fiscalPeriod;
        this.rate = rate;
        this.version = version;
        this.checksum = checksum;
        this.tenorDays = tenorDays;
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

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public void setFiscalPeriod(String fiscalPeriod) {
        this.fiscalPeriod = fiscalPeriod;
    }

    public double getRate() {
        return rate;
    }

    public void setRate(double rate) {
        this.rate = rate;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public String getChecksum() {
        return checksum;
    }

    public void setChecksum(String checksum) {
        this.checksum = checksum;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public RemeasurementAgreementStatus getStatus() {
        return status;
    }

    public void setStatus(RemeasurementAgreementStatus status) {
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

    public boolean canMoveTo(RemeasurementAgreementStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case SUSPENDED -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                switch (next) {
                    case ACTIVE -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                return next == RemeasurementAgreementStatus.SUSPENDED;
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

    public void moveTo(RemeasurementAgreementStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("remeasurement agreement %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public double effectiveValue() {
        return Math.round((double) version * rate * 100.0) / 100.0;
    }

    public RemeasurementAgreement copy() {
        return new RemeasurementAgreement(code, title, fiscalPeriod, rate, version, checksum, tenorDays, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
