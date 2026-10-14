package com.acme.finance.credit.limitbreach.breachagreement;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** A manual limit breach agreement. Its code is unique within a tenant. */
public final class ManualLimitBreachAgreement {
    private String code;
    private String label;
    private final String costCenter;
    private int capacity;
    private final Map<String, String> attributes;
    private String locale;
    private final String phone;
    private int revision;
    private ManualLimitBreachAgreementStatus status;

    public ManualLimitBreachAgreement(
            String code,
            String label,
            String costCenter,
            int capacity,
            Map<String, String> attributes,
            String locale,
            String phone,
            int revision,
            ManualLimitBreachAgreementStatus status) {
        this.code = code;
        this.label = label;
        this.costCenter = costCenter;
        this.capacity = capacity;
        this.attributes = attributes;
        this.locale = locale;
        this.phone = phone;
        this.revision = revision;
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

    public String getCostCenter() {
        return costCenter;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public String getLocale() {
        return locale;
    }

    public void setLocale(String locale) {
        this.locale = locale;
    }

    public String getPhone() {
        return phone;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public ManualLimitBreachAgreementStatus getStatus() {
        return status;
    }

    public void setStatus(ManualLimitBreachAgreementStatus status) {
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

    public boolean canMoveTo(ManualLimitBreachAgreementStatus next) {
        switch (status) {
            case CREATED -> {
                return next == ManualLimitBreachAgreementStatus.PUBLISHED;
            }
            case VALIDATED -> {
                switch (next) {
                    case PUBLISHED -> {
                        return true;
                    }
                }
                return false;
            }
            case PUBLISHED -> {
                return next == ManualLimitBreachAgreementStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(ManualLimitBreachAgreementStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("manual limit breach agreement %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String displayLabel() {
        return String.format("%s %s", "manual limit breach agreement", code);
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

    public double effectiveTotal() {
        return Math.round(((double) capacity - (double) revision) * 100.0) / 100.0;
    }

    public ManualLimitBreachAgreement copy() {
        return new ManualLimitBreachAgreement(
                code,
                label,
                costCenter,
                capacity,
                attributes,
                locale,
                phone,
                revision,
                status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
