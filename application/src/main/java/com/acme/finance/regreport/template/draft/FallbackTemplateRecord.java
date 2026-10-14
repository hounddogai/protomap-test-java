package com.acme.finance.regreport.template.draft;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** A fallback template record as the template team keeps it. */
public final class FallbackTemplateRecord {
    private String code;
    private final String name;
    private int startsAt;
    private final double taxRate;
    private String category;
    private final Map<String, String> attributes;
    private final boolean visible;
    private FallbackTemplateRecordStatus status;

    public FallbackTemplateRecord(
            String code,
            String name,
            int startsAt,
            double taxRate,
            String category,
            Map<String, String> attributes,
            boolean visible,
            FallbackTemplateRecordStatus status) {
        this.code = code;
        this.name = name;
        this.startsAt = startsAt;
        this.taxRate = taxRate;
        this.category = category;
        this.attributes = attributes;
        this.visible = visible;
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

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public boolean isVisible() {
        return visible;
    }

    public FallbackTemplateRecordStatus getStatus() {
        return status;
    }

    public void setStatus(FallbackTemplateRecordStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case EXPIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(FallbackTemplateRecordStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == FallbackTemplateRecordStatus.GRANTED || next == FallbackTemplateRecordStatus.EXPIRED;
            }
            case GRANTED -> {
                switch (next) {
                    case REVOKED, EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case REVOKED -> {
                return next == FallbackTemplateRecordStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(FallbackTemplateRecordStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("fallback template record %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s / %s", code, name);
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

    public double effectiveLoad() {
        return Math.round((double) startsAt * taxRate * 100.0) / 100.0;
    }

    public FallbackTemplateRecord copy() {
        return new FallbackTemplateRecord(code, name, startsAt, taxRate, category, attributes, visible, status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
