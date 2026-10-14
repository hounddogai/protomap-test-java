package com.acme.finance.credit.covenant.metric;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** A covenant rule as the covenant team keeps it. */
public final class CovenantRule {
    private final String code;
    private String title;
    private double budget;
    private double principal;
    private final double ratio;
    private int expiresAt;
    private final String glAccount;
    private String ownerId;
    private int version;
    private final Map<String, String> attributes;
    private CovenantRuleStatus status;

    public CovenantRule(
            String code,
            String title,
            double budget,
            double principal,
            double ratio,
            int expiresAt,
            String glAccount,
            String ownerId,
            int version,
            Map<String, String> attributes,
            CovenantRuleStatus status) {
        this.code = code;
        this.title = title;
        this.budget = budget;
        this.principal = principal;
        this.ratio = ratio;
        this.expiresAt = expiresAt;
        this.glAccount = glAccount;
        this.ownerId = ownerId;
        this.version = version;
        this.attributes = attributes;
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

    public double getBudget() {
        return budget;
    }

    public void setBudget(double budget) {
        this.budget = budget;
    }

    public double getPrincipal() {
        return principal;
    }

    public void setPrincipal(double principal) {
        this.principal = principal;
    }

    public double getRatio() {
        return ratio;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public void setOwnerId(String ownerId) {
        this.ownerId = ownerId;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public CovenantRuleStatus getStatus() {
        return status;
    }

    public void setStatus(CovenantRuleStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case WITHDRAWN -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(CovenantRuleStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == CovenantRuleStatus.WITHDRAWN;
            }
            case APPROVED -> {
                switch (next) {
                    case REJECTED, WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case REJECTED -> {
                return next == CovenantRuleStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(CovenantRuleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("covenant rule %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
        this.version += 1;
    }

    public String label() {
        return String.format("%s (%s)", code, title);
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

    public double projectedValue() {
        return Math.round(ratio * principal * 100.0) / 100.0;
    }

    public CovenantRule copy() {
        return new CovenantRule(
                code,
                title,
                budget,
                principal,
                ratio,
                expiresAt,
                glAccount,
                ownerId,
                version,
                attributes,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
