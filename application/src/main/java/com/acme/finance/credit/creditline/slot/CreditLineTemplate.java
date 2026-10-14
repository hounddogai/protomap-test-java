package com.acme.finance.credit.creditline.slot;

import com.acme.finance.kit.text.Text;

/** A credit line template as the credit line team keeps it. */
public final class CreditLineTemplate {
    private String code;
    private String name;
    private final String unit;
    private String phone;
    private int endsAt;
    private final String label;
    private CreditLineTemplateStatus status;

    public CreditLineTemplate(
            String code,
            String name,
            String unit,
            String phone,
            int endsAt,
            String label,
            CreditLineTemplateStatus status) {
        this.code = code;
        this.name = name;
        this.unit = unit;
        this.phone = phone;
        this.endsAt = endsAt;
        this.label = label;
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

    public String getUnit() {
        return unit;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public String getLabel() {
        return label;
    }

    public CreditLineTemplateStatus getStatus() {
        return status;
    }

    public void setStatus(CreditLineTemplateStatus status) {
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

    public boolean canMoveTo(CreditLineTemplateStatus next) {
        switch (status) {
            case OPEN -> {
                return next == CreditLineTemplateStatus.REOPENED || next == CreditLineTemplateStatus.ARCHIVED;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case REOPENED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                switch (next) {
                    case REOPENED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case REOPENED -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(CreditLineTemplateStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("credit line template %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s %s", "credit line template", code);
    }

    public double measuredValue() {
        return (double) endsAt;
    }

    public CreditLineTemplate copy() {
        return new CreditLineTemplate(code, name, unit, phone, endsAt, label, status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
