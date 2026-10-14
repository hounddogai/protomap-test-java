package com.acme.finance.credit.creditline.group;

import com.acme.finance.kit.text.Text;

/** A credit line mapping. Its code is unique within a tenant. */
public final class CreditLineMapping {
    private final String code;
    private String title;
    private final String description;
    private double interestRate;
    private int endsAt;
    private String entityCode;
    private int tenorDays;
    private CreditLineMappingStatus status;

    public CreditLineMapping(
            String code,
            String title,
            String description,
            double interestRate,
            int endsAt,
            String entityCode,
            int tenorDays,
            CreditLineMappingStatus status) {
        this.code = code;
        this.title = title;
        this.description = description;
        this.interestRate = interestRate;
        this.endsAt = endsAt;
        this.entityCode = entityCode;
        this.tenorDays = tenorDays;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(double interestRate) {
        this.interestRate = interestRate;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public void setEntityCode(String entityCode) {
        this.entityCode = entityCode;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public void setTenorDays(int tenorDays) {
        this.tenorDays = tenorDays;
    }

    public CreditLineMappingStatus getStatus() {
        return status;
    }

    public void setStatus(CreditLineMappingStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case RETIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(CreditLineMappingStatus next) {
        switch (status) {
            case CREATED -> {
                return next == CreditLineMappingStatus.PUBLISHED;
            }
            case VALIDATED -> {
                return next == CreditLineMappingStatus.PUBLISHED || next == CreditLineMappingStatus.RETIRED;
            }
            case PUBLISHED -> {
                return next == CreditLineMappingStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(CreditLineMappingStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("credit line mapping %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public double netLoad() {
        return Math.round(((double) endsAt - interestRate) * 100.0) / 100.0;
    }

    public CreditLineMapping copy() {
        return new CreditLineMapping(code, title, description, interestRate, endsAt, entityCode, tenorDays, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
