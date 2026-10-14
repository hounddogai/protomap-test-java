package com.acme.finance.regreport.template.audit;

import com.acme.finance.kit.text.Text;

/** A template claim. Its code is unique within a tenant. */
public final class TemplateClaim {
    private final String code;
    private String title;
    private String country;
    private final double weight;
    private String phone;
    private TemplateClaimStatus status;

    public TemplateClaim(
            String code,
            String title,
            String country,
            double weight,
            String phone,
            TemplateClaimStatus status) {
        this.code = code;
        this.title = title;
        this.country = country;
        this.weight = weight;
        this.phone = phone;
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

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public double getWeight() {
        return weight;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public TemplateClaimStatus getStatus() {
        return status;
    }

    public void setStatus(TemplateClaimStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case ARCHIVED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(TemplateClaimStatus next) {
        switch (status) {
            case OPEN -> {
                return next == TemplateClaimStatus.REOPENED || next == TemplateClaimStatus.ARCHIVED;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case RESOLVED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                return next == TemplateClaimStatus.REOPENED;
            }
            case REOPENED -> {
                return next == TemplateClaimStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(TemplateClaimStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("template claim %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public double measuredValue() {
        return weight;
    }

    public TemplateClaim copy() {
        return new TemplateClaim(code, title, country, weight, phone, status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
