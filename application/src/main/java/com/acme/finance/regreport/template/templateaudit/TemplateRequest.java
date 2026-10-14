package com.acme.finance.regreport.template.templateaudit;

import com.acme.finance.kit.text.Text;

/** A template request as the template team keeps it. */
public final class TemplateRequest {
    private String code;
    private String name;
    private final String glAccount;
    private double interestRate;
    private final int quantity;
    private final int windowDays;
    private final String contactEmail;
    private TemplateRequestStatus status;

    public TemplateRequest(
            String code,
            String name,
            String glAccount,
            double interestRate,
            int quantity,
            int windowDays,
            String contactEmail,
            TemplateRequestStatus status) {
        this.code = code;
        this.name = name;
        this.glAccount = glAccount;
        this.interestRate = interestRate;
        this.quantity = quantity;
        this.windowDays = windowDays;
        this.contactEmail = contactEmail;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(double interestRate) {
        this.interestRate = interestRate;
    }

    public int getQuantity() {
        return quantity;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public TemplateRequestStatus getStatus() {
        return status;
    }

    public void setStatus(TemplateRequestStatus status) {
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

    public boolean canMoveTo(TemplateRequestStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case PUBLISHED, RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case PUBLISHED -> {
                return next == TemplateRequestStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(TemplateRequestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("template request %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public double projectedLoad() {
        return Math.round((double) quantity * interestRate * 100.0) / 100.0;
    }

    public TemplateRequest copy() {
        return new TemplateRequest(code, name, glAccount, interestRate, quantity, windowDays, contactEmail, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
