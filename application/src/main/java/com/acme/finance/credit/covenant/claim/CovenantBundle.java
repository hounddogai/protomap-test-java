package com.acme.finance.credit.covenant.claim;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** A covenant bundle. Its code is unique within a tenant. */
public final class CovenantBundle {
    private String code;
    private String name;
    private final String summary;
    private String phone;
    private final Map<String, String> attributes;
    private final double score;
    private CovenantBundleStatus status;

    public CovenantBundle(
            String code,
            String name,
            String summary,
            String phone,
            Map<String, String> attributes,
            double score,
            CovenantBundleStatus status) {
        this.code = code;
        this.name = name;
        this.summary = summary;
        this.phone = phone;
        this.attributes = attributes;
        this.score = score;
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

    public String getSummary() {
        return summary;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public double getScore() {
        return score;
    }

    public CovenantBundleStatus getStatus() {
        return status;
    }

    public void setStatus(CovenantBundleStatus status) {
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

    public boolean canMoveTo(CovenantBundleStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case VALIDATED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                return next == CovenantBundleStatus.PUBLISHED || next == CovenantBundleStatus.RETIRED;
            }
            case PUBLISHED -> {
                return next == CovenantBundleStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(CovenantBundleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("covenant bundle %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, name);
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
        return score;
    }

    public CovenantBundle copy() {
        return new CovenantBundle(code, name, summary, phone, attributes, score, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
